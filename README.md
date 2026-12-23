# ScalaU

ScalaU is a Scala library for calculations with physical dimensions and units of measure. Dimensional mistakes are compile errors, and units of the same dimension convert automatically.

```scala
import scalau.units.Units_SI_extra._

val distance = 15._km + 25._ft          // Length: units mix freely
val speed    = distance / 5._min        // Speed: the result type is inferred
val energy   = 10._N * 3._m             // Energy

println(speed get "_km__h")             // about 180.09

// 15._km + 5._min                      // does not compile: Length + Time
// 15._km + 5.0                         // does not compile: 5.0 has no dimension
// 2._m2 * 3._m2                        // does not compile: not an allowed operation
```

## Why ScalaU?

Many unit libraries accept any multiplication and derive a new unit from it. ScalaU only allows the operations that are listed in a configuration file. Multiplying a length by a length gives an area, but multiplying two areas is an error, because a four-dimensional "volume" has no physical meaning.

The price is that every operation has to be listed. [Adding one](#adding-units-dimensions-and-operations) takes a single line. See also the [comparison with other libraries](#comparison-with-other-libraries).

## Getting started

You need a JDK (tested with Java 17) and [sbt](https://www.scala-sbt.org/). ScalaU uses Scala 2.13.

The library isn't published to a public repository, so install it locally first:

```
sbt publishLocal
```

Then add it to your own project's `build.sbt`:

```
libraryDependencies += "Scalau" %% "scalau" % "0.3-SNAPSHOT"
```

## Unit sets

Import **one** of these. Each set defines its own types, so a `Length` from one set is not a `Length` in another.

| Import | Contents |
|---|---|
| `scalau.units.Units_SI._` | Metric units and `_degC`, plus the `Scalar`, `Cycles` and `Decays` dimensions |
| `scalau.units.Units_SI_extra._` | SI dimensions, plus common other units such as `_mi`, `_yd`, `_ft`, `_in`, `_lb`, `_oz`, `_mph`, `_psi`, `_degF`, `_hp` and `_Toe` |
| `scalau.units.Units_Imperial._` | `_mi`, `_yd`, `_ft`, `_in`, `_lb`, `_oz`, `_mph`, `_psi`, `_degF`, `_hp`, `_acre`, `_gallonUS` and `_gallonUK`; no luminosity or chemical amount |

The full lists of units are in [`src/main/config`](src/main/config).

## Usage

The examples below use `Units_SI_extra`.

### Creating quantities

Call a unit on a number. Values are stored in the main unit of their dimension, such as meters for `Length`.

```scala
import scalau.units.Units_SI_extra._

val len   = 25._ft
val accel = 9.81._m__s2
val raw   = new Length(7.62)            // the value is in the main unit, meters

println(len)                            // 7.620000 _m (Length)
```

### Unit names

One underscore means a positive power and two underscores mean a negative power. A number after the unit is the exponent.

| Name | Unit |
|---|---|
| `_m2` | m² |
| `_m__s` | m/s |
| `_m__s2` | m/s² |
| `__ohm` | 1/Ω |

### Converting to a unit

```scala
import scalau.units.Units_SI_extra._

val len = 1.5._km

len.get                                 // 1500.0, in the main unit
len get "_ft"                           // about 4921.26
5.5._ft.get("_ft", "_in")               // about 5 "_ft" and 6 "_in"
3725._s.get("_hour", "_min", "_s")      // 1 "_hour", 2 "_min" and 5 "_s"
```

With several units, the smallest one gets the remainder and the others get whole numbers.

Unit names are strings here, so a wrong one is only found at runtime: `len get "_furlong"` throws an `IllegalArgumentException` that lists the valid units. Dividing by a unit is checked by the compiler instead: `len / 1._ft`.

### Arithmetic

```scala
import scalau.units.Units_SI_extra._

val total: Length      = 14._m + 25._ft - 1._m
val twice: Length      = 2 * total      // or total * 2
val ratio: Double      = 10._m / 4._m   // same dimension: a plain number
val area:  Area        = 3._m * 4._m
val side:  Length      = 16._m2.sqrt
val freq:  Frequency   = 1.0 / 2._s

// speed after falling 5 m: v = sqrt(2 * a * s)
val fall:  Speed       = (2 * (10._m__s2 * 5._m)).sqrt
```

`-length` and `length.abs` also work, and collections of one dimension can be sorted:

```scala
import scalau.units.Units_SI_extra._

val lengths = List(1._km, 2._m, 3._ft)

lengths.max                             // 1000 m
lengths.sorted                          // 3 ft, 2 m, 1 km
lengths.reduce(_ + _)                   // the total
```

An operation that isn't allowed gives a compile error such as `Area * Area is not an allowed operation` (with the full type names).

Keep the dot when a unit follows an operator. Scala reads `speed + 100 _m__s` as `(speed + 100)._m__s`, which does not compile. Write `speed + 100._m__s`.

### Temperature

Temperatures are stored in kelvin. `_degC` and `_degF` are points on a scale, so use `_K` for differences:

```scala
import scalau.units.Units_SI_extra._

val room = 20._degC                     // 293.15 K

room get "_degF"                        // about 68
(room + 5._K) get "_degC"               // about 25
25._degC - room                         // about 5 K
```

Don't add two such temperatures. `20._degC + 5._degC` compiles, but it adds 293.15 K and 278.15 K.

### Comparing

```scala
import scalau.units.Units_SI_extra._

1._km > 900._m                          // true
1._km == 1000._m                        // true
1._km === 1000._m                       // true, and checked by the compiler

1._m == 1._s                            // compiles, but is always false
// 1._m === 1._s                        // does not compile
```

Prefer `===` and `=!=`, since Scala's own `==` accepts values of any type. Both compare exactly, so see [Known issues](#known-issues) for values that come from calculations or different units.

### One-off operations

To allow an extra operation in your own code, define an implicit for it:

```scala
import scalau.units.Units_SI_extra._

implicit def illuminanceTimesArea(a: Illuminance, b: Area): LuminousFlux =
  new LuminousFlux(a.x * b.x)

val flux = 500._lx * 4._m2              // LuminousFlux, 2000 lm
```

## Supported operations

Each line also works with the factors swapped, and as a division: `Energy = Force * Length` also gives `Energy / Force` and `Energy / Length`. Squares also support `.sqrt`.

| Area | Operations |
|---|---|
| Geometry | `Area = Length * Length`<br>`Volume = Area * Length` |
| Motion | `Length = Speed * Time`<br>`Speed = Acceleration * Time`<br>`Speed = Length * Frequency`<br>`SpeedSquared = Speed * Speed`<br>`SpeedSquared = Acceleration * Length` |
| Force and energy | `Force = Mass * Acceleration`<br>`Force = Pressure * Area`<br>`Mass = Density * Volume`<br>`Momentum = Mass * Speed`<br>`Momentum = Force * Time`<br>`Energy = Force * Length`<br>`Energy = Pressure * Volume`<br>`Energy = Mass * SpeedSquared`<br>`Energy = Power * Time`<br>`Power = Force * Speed` |
| Rotation | `Angle = AngularVelocity * Time`<br>`Energy = Torque * Angle`<br>`Power = Torque * AngularVelocity` |
| Electricity | `Voltage = ElectricCurrent * Resistance`<br>`Power = Voltage * ElectricCurrent`<br>`Energy = ElectricCharge * Voltage`<br>`ElectricCharge = ElectricCurrent * Time`<br>`ElectricCharge = Capacitance * Voltage`<br>`ElectricCurrent = Conductance * Voltage` |
| Magnetism | `MagneticFlux = Voltage * Time`<br>`MagneticFlux = MagneticFluxDensity * Area`<br>`MagneticFlux = Inductance * ElectricCurrent` |
| Reciprocals | `Frequency = 1 / Time`<br>`Conductance = 1 / Resistance` |
| Counts (`Units_SI` only) | `Cycles = Frequency * Time`<br>`Decays = Radioactivity * Time` |

## Adding units, dimensions and operations

The files in `src/main/scala/scalau/units` are generated, so don't edit them. Edit the matching `src/main/config/UnitsDef_*.txt` instead. For example, to add heat capacity:

```
##Dimensions##
// Name; base units; main unit; other units, with their size in the main unit
HeatCapacity; _kg_m2__s2__K; _J__K; _kJ__K=1000

##Operations##
Energy=HeatCapacity*Temperature
```

The two sections already exist, so add your lines to them. An operation is either `A=B*C` or `A=1/B`. Units with a different zero point have an offset after the factor, such as `_degC=1+273.15`.

Then regenerate the set you changed (`SI`, `SI_extra` or `Imperial`) and run the tests:

```
sbt "runMain scalau.generator.CodeGen SI"
sbt test
```

A unit name can belong to only one dimension in a set. The tests check that the operations are dimensionally correct and that the generated files match the configuration.

## Known issues

**A mistake in a config file can block the generator.** The generator doesn't check that the dimensions in an operation exist. A typo such as `Force=Mas*Acceleration` generates code that doesn't compile, and since the generator is part of the same sbt project, it can't run again after that. To recover, correct the config file, restore the last committed unit sets and regenerate:

```
git checkout -- src/main/scala/scalau/units
sbt "runMain scalau.generator.CodeGen SI"
```

**Other config mistakes are not reported clearly.** Check your changes to the config files, because:

- If a dimension lists the same unit twice, the last factor is used without a warning.
- The main unit must not have a factor. `Area; _m2; _m2=5` gives the main unit the wrong name `_m2=5`.
- A malformed operation stops the generator with an unhelpful error, such as `ArrayIndexOutOfBoundsException`.

**Equal quantities can compare as different.** Values are `Double`s and are compared exactly, so rounding errors matter: `3._ft == 36._in` is false. Compare with a tolerance instead:

```scala
import scalau.units.Units_SI_extra._

3._ft == 36._in                         // false
(3._ft - 36._in).abs < 1e-9._m          // true
```

**`toString` hides small values and depends on the system's language.** It always shows six decimals, so `1e-9._m` prints as `0.000000 _m (Length)`, and on a German system `1.5._m` prints as `1,500000 _m (Length)`. Use `get` when you need the exact number or a stable format.

## Limitations

- A pair of dimensions has only one result type. `Force * Length` is always `Energy`, never `Torque` (create a torque with `_N_m__rad`), and `Energy / Mass` is `SpeedSquared`, not `AbsorbedDose`.
- Every quantity is an object, so calculations are slower than with plain `Double`s.

## Comparison with other libraries

ScalaU is a small library with one distinctive idea: the allowed operations and the units are a plain list that you control. The libraries below are more mature, published and more widely used, and for most projects one of them is the better choice.

| Library | Language | Units are checked | m² × m² | Overhead when running |
|---|---|---|---|---|
| **ScalaU** | Scala 2.13 | When compiling | Error, unless you list it | One object per quantity |
| [Squants](https://github.com/typelevel/squants) | Scala 2 and 3 | When compiling | Error | One object per quantity |
| [coulomb](https://github.com/erikerlandson/coulomb) | Scala 3 | When compiling | m⁴ | Not compared |
| [Indriya](https://github.com/unitsofmeasurement/indriya) (JSR 385) | Java | Partly: the type of a product or quotient is checked when running | m⁴ | One object per quantity |
| [F# units of measure](https://learn.microsoft.com/en-us/dotnet/fsharp/language-reference/units-of-measure) | F#, built in | When compiling | m⁴ | None |
| [uom](https://github.com/iliekturtles/uom) | Rust | When compiling | m⁴ | None |
| [mp-units](https://github.com/mpusz/mp-units) | C++20 | When compiling | m⁴ | None |
| [Pint](https://github.com/hgrecco/pint) | Python | When running | m⁴ | One object per quantity or array |

As of December 2026. "None" is what the projects themselves state.

### Squants

The closest relative: it also has a class for each dimension and a fixed set of operations. It is the more complete library, with approximate comparison (`=~`), vectors, money and prices. Quantities remember their unit, so `Celsius(20) + Celsius(5)` is 25 °C and `Feet(3) == Inches(36)` is true, while ScalaU converts everything to the main unit. That makes the first a [temperature mistake](#temperature) and the second [false](#known-issues).

In ScalaU, the dimensions, units and operations are in a short text file, and the classes are generated from it. That makes it easy to define your own closed set, and a test checks that each operation is dimensionally correct.

### coulomb

Units are type expressions such as `Meter / Second`, so any combination works without being defined first. It supports several number types, including exact ones, and adding two absolute temperatures is a compile error. Choose it for Scala 3 if you want flexible units. Current versions don't support Scala 2.

### Other languages

- **Indriya** is the reference implementation of the Java units standard. A `Quantity<Length>` is checked by the compiler, but multiplying and dividing return a `Quantity<?>`, which `asType` checks when the program runs.
- **F#** checks units in the compiler and removes them afterwards. You write conversions between units, such as feet and meters, yourself.
- **uom** supports many number types, and keeps absolute temperatures and temperature differences apart.
- **mp-units** also tells apart quantities with the same dimension, such as potential and kinetic energy. ScalaU does this only for separately defined dimensions, such as `AbsorbedDose` and `EquivalentDose`.
- **Pint** finds mistakes only when the code runs, but has a large list of units and works with NumPy arrays.

### When to choose ScalaU

- You use Scala 2.13 and want only the operations you list to compile.
- You want to define a small set of dimensions and units in one readable file.
- You want code that is small enough to read and change.

Choose another library if you need Scala 3, number types other than `Double`, a published package or the best performance.

## Project layout

| Path | Contents |
|---|---|
| `.github/workflows` | Automated tests on GitHub |
| `src/main/config` | Definitions of dimensions, units and operations |
| `src/main/scala/scalau` | Core library |
| `src/main/scala/scalau/generator` | Code generator |
| `src/main/scala/scalau/units` | Generated unit sets |
| `src/test/scala/scalau` | Tests, and a small benchmark (`SpeedTest`) |

## License

[MIT](LICENSE)
