/*
 * DO NOT MODIFY THIS FILE. It is code-generated from config/UnitsDef_SI.txt
 */
package scalau.units

import scalau._

object Units_SI {

	class Length(x:Double) extends Quantity(x) with Addable with Multipliable[Length] with Comparable {
		type Impl = Length
		def build(x:Double) = new Length(x)
		def baseUnits = "_m"
		def mainUnit = "_m"
		def allUnits = Length.allUnits
	}
	object Length {
		val allUnits = Map[String, Double]("_m" -> 1.0, "_km" -> 1000.0, "_cm" -> 0.01, "_mm" -> 0.001)
		implicit val ordering: Ordering[Length] = Quantity.orderingOf[Length]
	}

	class Mass(x:Double) extends Quantity(x) with Addable with Multipliable[Mass] with Comparable {
		type Impl = Mass
		def build(x:Double) = new Mass(x)
		def baseUnits = "_kg"
		def mainUnit = "_kg"
		def allUnits = Mass.allUnits
	}
	object Mass {
		val allUnits = Map[String, Double]("_kg" -> 1.0, "_tonne" -> 1000.0, "_gram" -> 0.001)
		implicit val ordering: Ordering[Mass] = Quantity.orderingOf[Mass]
	}

	class Time(x:Double) extends Quantity(x) with Addable with Multipliable[Time] with Comparable {
		type Impl = Time
		def build(x:Double) = new Time(x)
		def baseUnits = "_s"
		def mainUnit = "_s"
		def allUnits = Time.allUnits
	}
	object Time {
		val allUnits = Map[String, Double]("_second" -> 1.0, "_s" -> 1.0, "_hour" -> 3600.0, "_sec" -> 1.0, "_min" -> 60.0)
		implicit val ordering: Ordering[Time] = Quantity.orderingOf[Time]
	}

	class ElectricCurrent(x:Double) extends Quantity(x) with Addable with Multipliable[ElectricCurrent] with Comparable {
		type Impl = ElectricCurrent
		def build(x:Double) = new ElectricCurrent(x)
		def baseUnits = "_A"
		def mainUnit = "_A"
		def allUnits = ElectricCurrent.allUnits
	}
	object ElectricCurrent {
		val allUnits = Map[String, Double]("_A" -> 1.0)
		implicit val ordering: Ordering[ElectricCurrent] = Quantity.orderingOf[ElectricCurrent]
	}

	class Temperature(x:Double) extends Quantity(x) with Addable with Multipliable[Temperature] with Comparable {
		type Impl = Temperature
		def build(x:Double) = new Temperature(x)
		def baseUnits = "_K"
		def mainUnit = "_K"
		def allUnits = Temperature.allUnits
		override def offsets = Temperature.offsets
	}
	object Temperature {
		val allUnits = Map[String, Double]("_K" -> 1.0, "_degC" -> 1.0)
		val offsets = Map[String, Double]("_degC" -> 273.15)
		implicit val ordering: Ordering[Temperature] = Quantity.orderingOf[Temperature]
	}

	class LumIntensity(x:Double) extends Quantity(x) with Addable with Multipliable[LumIntensity] with Comparable {
		type Impl = LumIntensity
		def build(x:Double) = new LumIntensity(x)
		def baseUnits = "_cd"
		def mainUnit = "_cd"
		def allUnits = LumIntensity.allUnits
	}
	object LumIntensity {
		val allUnits = Map[String, Double]("_cd" -> 1.0)
		implicit val ordering: Ordering[LumIntensity] = Quantity.orderingOf[LumIntensity]
	}

	class ChemicalAmount(x:Double) extends Quantity(x) with Addable with Multipliable[ChemicalAmount] with Comparable {
		type Impl = ChemicalAmount
		def build(x:Double) = new ChemicalAmount(x)
		def baseUnits = "_mol"
		def mainUnit = "_mol"
		def allUnits = ChemicalAmount.allUnits
	}
	object ChemicalAmount {
		val allUnits = Map[String, Double]("_mol" -> 1.0)
		implicit val ordering: Ordering[ChemicalAmount] = Quantity.orderingOf[ChemicalAmount]
	}

	class Scalar(x:Double) extends Quantity(x) with Addable with Multipliable[Scalar] with Comparable {
		type Impl = Scalar
		def build(x:Double) = new Scalar(x)
		def baseUnits = "_scalar"
		def mainUnit = "_scalar"
		def allUnits = Scalar.allUnits
	}
	object Scalar {
		val allUnits = Map[String, Double]("_scalar" -> 1.0)
		implicit val ordering: Ordering[Scalar] = Quantity.orderingOf[Scalar]
	}

	class Frequency(x:Double) extends Quantity(x) with Addable with Multipliable[Frequency] with Comparable {
		type Impl = Frequency
		def build(x:Double) = new Frequency(x)
		def baseUnits = "__s"
		def mainUnit = "_Hz"
		def allUnits = Frequency.allUnits
	}
	object Frequency {
		val allUnits = Map[String, Double]("_Hz" -> 1.0)
		implicit val ordering: Ordering[Frequency] = Quantity.orderingOf[Frequency]
	}

	class Angle(x:Double) extends Quantity(x) with Addable with Multipliable[Angle] with Comparable {
		type Impl = Angle
		def build(x:Double) = new Angle(x)
		def baseUnits = "_rad"
		def mainUnit = "_rad"
		def allUnits = Angle.allUnits
	}
	object Angle {
		val allUnits = Map[String, Double]("_rad" -> 1.0, "_degree" -> 0.017453292519943295)
		implicit val ordering: Ordering[Angle] = Quantity.orderingOf[Angle]
	}

	class SolidAngle(x:Double) extends Quantity(x) with Addable with Multipliable[SolidAngle] with Comparable {
		type Impl = SolidAngle
		def build(x:Double) = new SolidAngle(x)
		def baseUnits = "_sr"
		def mainUnit = "_sr"
		def allUnits = SolidAngle.allUnits
	}
	object SolidAngle {
		val allUnits = Map[String, Double]("_sr" -> 1.0)
		implicit val ordering: Ordering[SolidAngle] = Quantity.orderingOf[SolidAngle]
	}

	class Force(x:Double) extends Quantity(x) with Addable with Multipliable[Force] with Comparable {
		type Impl = Force
		def build(x:Double) = new Force(x)
		def baseUnits = "_kg_m__s2"
		def mainUnit = "_N"
		def allUnits = Force.allUnits
	}
	object Force {
		val allUnits = Map[String, Double]("_N" -> 1.0)
		implicit val ordering: Ordering[Force] = Quantity.orderingOf[Force]
	}

	class Pressure(x:Double) extends Quantity(x) with Addable with Multipliable[Pressure] with Comparable {
		type Impl = Pressure
		def build(x:Double) = new Pressure(x)
		def baseUnits = "_kg__m__s2"
		def mainUnit = "_Pa"
		def allUnits = Pressure.allUnits
	}
	object Pressure {
		val allUnits = Map[String, Double]("_Pa" -> 1.0, "_N__m2" -> 1.0, "_kPa" -> 1000.0)
		implicit val ordering: Ordering[Pressure] = Quantity.orderingOf[Pressure]
	}

	class Energy(x:Double) extends Quantity(x) with Addable with Multipliable[Energy] with Comparable {
		type Impl = Energy
		def build(x:Double) = new Energy(x)
		def baseUnits = "_kg_m2__s2"
		def mainUnit = "_J"
		def allUnits = Energy.allUnits
	}
	object Energy {
		val allUnits = Map[String, Double]("_N_m" -> 1.0, "_C_V" -> 1.0, "_J" -> 1.0, "_kWh" -> 3600000.0, "_W_s" -> 1.0)
		implicit val ordering: Ordering[Energy] = Quantity.orderingOf[Energy]
	}

	class Power(x:Double) extends Quantity(x) with Addable with Multipliable[Power] with Comparable {
		type Impl = Power
		def build(x:Double) = new Power(x)
		def baseUnits = "_kg_m2__s3"
		def mainUnit = "_W"
		def allUnits = Power.allUnits
	}
	object Power {
		val allUnits = Map[String, Double]("_W" -> 1.0, "_J__s" -> 1.0, "_V_A" -> 1.0, "_kW" -> 1000.0)
		implicit val ordering: Ordering[Power] = Quantity.orderingOf[Power]
	}

	class ElectricCharge(x:Double) extends Quantity(x) with Addable with Multipliable[ElectricCharge] with Comparable {
		type Impl = ElectricCharge
		def build(x:Double) = new ElectricCharge(x)
		def baseUnits = "_s_A"
		def mainUnit = "_C"
		def allUnits = ElectricCharge.allUnits
	}
	object ElectricCharge {
		val allUnits = Map[String, Double]("_C" -> 1.0)
		implicit val ordering: Ordering[ElectricCharge] = Quantity.orderingOf[ElectricCharge]
	}

	class Voltage(x:Double) extends Quantity(x) with Addable with Multipliable[Voltage] with Comparable {
		type Impl = Voltage
		def build(x:Double) = new Voltage(x)
		def baseUnits = "_kg_m2__s3__A"
		def mainUnit = "_V"
		def allUnits = Voltage.allUnits
	}
	object Voltage {
		val allUnits = Map[String, Double]("_V" -> 1.0, "_W__A" -> 1.0, "_J__C" -> 1.0)
		implicit val ordering: Ordering[Voltage] = Quantity.orderingOf[Voltage]
	}

	class Capacitance(x:Double) extends Quantity(x) with Addable with Multipliable[Capacitance] with Comparable {
		type Impl = Capacitance
		def build(x:Double) = new Capacitance(x)
		def baseUnits = "__kg__m2_s4_A2"
		def mainUnit = "_F"
		def allUnits = Capacitance.allUnits
	}
	object Capacitance {
		val allUnits = Map[String, Double]("_F" -> 1.0, "_C__V" -> 1.0)
		implicit val ordering: Ordering[Capacitance] = Quantity.orderingOf[Capacitance]
	}

	class Resistance(x:Double) extends Quantity(x) with Addable with Multipliable[Resistance] with Comparable {
		type Impl = Resistance
		def build(x:Double) = new Resistance(x)
		def baseUnits = "_kg_m2__s3__A2"
		def mainUnit = "_ohm"
		def allUnits = Resistance.allUnits
	}
	object Resistance {
		val allUnits = Map[String, Double]("_ohm" -> 1.0, "_V__A" -> 1.0)
		implicit val ordering: Ordering[Resistance] = Quantity.orderingOf[Resistance]
	}

	class Conductance(x:Double) extends Quantity(x) with Addable with Multipliable[Conductance] with Comparable {
		type Impl = Conductance
		def build(x:Double) = new Conductance(x)
		def baseUnits = "__kg__m2_s3_A2"
		def mainUnit = "_S"
		def allUnits = Conductance.allUnits
	}
	object Conductance {
		val allUnits = Map[String, Double]("_S" -> 1.0, "__ohm" -> 1.0, "_A__V" -> 1.0)
		implicit val ordering: Ordering[Conductance] = Quantity.orderingOf[Conductance]
	}

	class MagneticFlux(x:Double) extends Quantity(x) with Addable with Multipliable[MagneticFlux] with Comparable {
		type Impl = MagneticFlux
		def build(x:Double) = new MagneticFlux(x)
		def baseUnits = "_kg_m2__s2__A"
		def mainUnit = "_Wb"
		def allUnits = MagneticFlux.allUnits
	}
	object MagneticFlux {
		val allUnits = Map[String, Double]("_Wb" -> 1.0, "_J__A" -> 1.0)
		implicit val ordering: Ordering[MagneticFlux] = Quantity.orderingOf[MagneticFlux]
	}

	class MagneticFluxDensity(x:Double) extends Quantity(x) with Addable with Multipliable[MagneticFluxDensity] with Comparable {
		type Impl = MagneticFluxDensity
		def build(x:Double) = new MagneticFluxDensity(x)
		def baseUnits = "_kg__s2__A"
		def mainUnit = "_T"
		def allUnits = MagneticFluxDensity.allUnits
	}
	object MagneticFluxDensity {
		val allUnits = Map[String, Double]("_T" -> 1.0)
		implicit val ordering: Ordering[MagneticFluxDensity] = Quantity.orderingOf[MagneticFluxDensity]
	}

	class Inductance(x:Double) extends Quantity(x) with Addable with Multipliable[Inductance] with Comparable {
		type Impl = Inductance
		def build(x:Double) = new Inductance(x)
		def baseUnits = "_kg_m2__s2__A2"
		def mainUnit = "_H"
		def allUnits = Inductance.allUnits
	}
	object Inductance {
		val allUnits = Map[String, Double]("_H" -> 1.0)
		implicit val ordering: Ordering[Inductance] = Quantity.orderingOf[Inductance]
	}

	class LuminousFlux(x:Double) extends Quantity(x) with Addable with Multipliable[LuminousFlux] with Comparable {
		type Impl = LuminousFlux
		def build(x:Double) = new LuminousFlux(x)
		def baseUnits = "_cd"
		def mainUnit = "_lm"
		def allUnits = LuminousFlux.allUnits
	}
	object LuminousFlux {
		val allUnits = Map[String, Double]("_lm" -> 1.0, "_cd_sr" -> 1.0)
		implicit val ordering: Ordering[LuminousFlux] = Quantity.orderingOf[LuminousFlux]
	}

	class Illuminance(x:Double) extends Quantity(x) with Addable with Multipliable[Illuminance] with Comparable {
		type Impl = Illuminance
		def build(x:Double) = new Illuminance(x)
		def baseUnits = "__m2_cd"
		def mainUnit = "_lx"
		def allUnits = Illuminance.allUnits
	}
	object Illuminance {
		val allUnits = Map[String, Double]("_lx" -> 1.0, "_lm__m2" -> 1.0)
		implicit val ordering: Ordering[Illuminance] = Quantity.orderingOf[Illuminance]
	}

	class Radioactivity(x:Double) extends Quantity(x) with Addable with Multipliable[Radioactivity] with Comparable {
		type Impl = Radioactivity
		def build(x:Double) = new Radioactivity(x)
		def baseUnits = "__s"
		def mainUnit = "_Bq"
		def allUnits = Radioactivity.allUnits
	}
	object Radioactivity {
		val allUnits = Map[String, Double]("_Bq" -> 1.0)
		implicit val ordering: Ordering[Radioactivity] = Quantity.orderingOf[Radioactivity]
	}

	class AbsorbedDose(x:Double) extends Quantity(x) with Addable with Multipliable[AbsorbedDose] with Comparable {
		type Impl = AbsorbedDose
		def build(x:Double) = new AbsorbedDose(x)
		def baseUnits = "_m2__s2"
		def mainUnit = "_Gy"
		def allUnits = AbsorbedDose.allUnits
	}
	object AbsorbedDose {
		val allUnits = Map[String, Double]("_Gy" -> 1.0, "_J__kg" -> 1.0)
		implicit val ordering: Ordering[AbsorbedDose] = Quantity.orderingOf[AbsorbedDose]
	}

	class EquivalentDose(x:Double) extends Quantity(x) with Addable with Multipliable[EquivalentDose] with Comparable {
		type Impl = EquivalentDose
		def build(x:Double) = new EquivalentDose(x)
		def baseUnits = "_m2__s2"
		def mainUnit = "_Sv"
		def allUnits = EquivalentDose.allUnits
	}
	object EquivalentDose {
		val allUnits = Map[String, Double]("_Sv" -> 1.0)
		implicit val ordering: Ordering[EquivalentDose] = Quantity.orderingOf[EquivalentDose]
	}

	class CatalyticActivity(x:Double) extends Quantity(x) with Addable with Multipliable[CatalyticActivity] with Comparable {
		type Impl = CatalyticActivity
		def build(x:Double) = new CatalyticActivity(x)
		def baseUnits = "_mol__s"
		def mainUnit = "_kat"
		def allUnits = CatalyticActivity.allUnits
	}
	object CatalyticActivity {
		val allUnits = Map[String, Double]("_kat" -> 1.0)
		implicit val ordering: Ordering[CatalyticActivity] = Quantity.orderingOf[CatalyticActivity]
	}

	class Area(x:Double) extends Quantity(x) with Addable with Multipliable[Area] with Comparable {
		type Impl = Area
		def build(x:Double) = new Area(x)
		def baseUnits = "_m2"
		def mainUnit = "_m2"
		def allUnits = Area.allUnits
	}
	object Area {
		val allUnits = Map[String, Double]("_m2" -> 1.0)
		implicit val ordering: Ordering[Area] = Quantity.orderingOf[Area]
	}

	class Volume(x:Double) extends Quantity(x) with Addable with Multipliable[Volume] with Comparable {
		type Impl = Volume
		def build(x:Double) = new Volume(x)
		def baseUnits = "_m3"
		def mainUnit = "_m3"
		def allUnits = Volume.allUnits
	}
	object Volume {
		val allUnits = Map[String, Double]("_m3" -> 1.0, "_L" -> 0.001, "_mL" -> 1.0E-6)
		implicit val ordering: Ordering[Volume] = Quantity.orderingOf[Volume]
	}

	class Speed(x:Double) extends Quantity(x) with Addable with Multipliable[Speed] with Comparable {
		type Impl = Speed
		def build(x:Double) = new Speed(x)
		def baseUnits = "_m__s"
		def mainUnit = "_m__s"
		def allUnits = Speed.allUnits
	}
	object Speed {
		val allUnits = Map[String, Double]("_m__s" -> 1.0, "_km__hour" -> 0.2777777777777778, "_km__h" -> 0.2777777777777778)
		implicit val ordering: Ordering[Speed] = Quantity.orderingOf[Speed]
	}

	class Acceleration(x:Double) extends Quantity(x) with Addable with Multipliable[Acceleration] with Comparable {
		type Impl = Acceleration
		def build(x:Double) = new Acceleration(x)
		def baseUnits = "_m__s2"
		def mainUnit = "_m__s2"
		def allUnits = Acceleration.allUnits
	}
	object Acceleration {
		val allUnits = Map[String, Double]("_m__s2" -> 1.0)
		implicit val ordering: Ordering[Acceleration] = Quantity.orderingOf[Acceleration]
	}

	class SpeedSquared(x:Double) extends Quantity(x) with Addable with Multipliable[SpeedSquared] with Comparable {
		type Impl = SpeedSquared
		def build(x:Double) = new SpeedSquared(x)
		def baseUnits = "_m2__s2"
		def mainUnit = "_m2__s2"
		def allUnits = SpeedSquared.allUnits
	}
	object SpeedSquared {
		val allUnits = Map[String, Double]("_m2__s2" -> 1.0)
		implicit val ordering: Ordering[SpeedSquared] = Quantity.orderingOf[SpeedSquared]
	}

	class Density(x:Double) extends Quantity(x) with Addable with Multipliable[Density] with Comparable {
		type Impl = Density
		def build(x:Double) = new Density(x)
		def baseUnits = "_kg__m3"
		def mainUnit = "_kg__m3"
		def allUnits = Density.allUnits
	}
	object Density {
		val allUnits = Map[String, Double]("_kg__m3" -> 1.0, "_gram__cm3" -> 1000.0)
		implicit val ordering: Ordering[Density] = Quantity.orderingOf[Density]
	}

	class Momentum(x:Double) extends Quantity(x) with Addable with Multipliable[Momentum] with Comparable {
		type Impl = Momentum
		def build(x:Double) = new Momentum(x)
		def baseUnits = "_kg_m__s"
		def mainUnit = "_kg_m__s"
		def allUnits = Momentum.allUnits
	}
	object Momentum {
		val allUnits = Map[String, Double]("_kg_m__s" -> 1.0, "_N_s" -> 1.0)
		implicit val ordering: Ordering[Momentum] = Quantity.orderingOf[Momentum]
	}

	class AngularVelocity(x:Double) extends Quantity(x) with Addable with Multipliable[AngularVelocity] with Comparable {
		type Impl = AngularVelocity
		def build(x:Double) = new AngularVelocity(x)
		def baseUnits = "_rad__s"
		def mainUnit = "_rad__s"
		def allUnits = AngularVelocity.allUnits
	}
	object AngularVelocity {
		val allUnits = Map[String, Double]("_rad__s" -> 1.0, "_degree__s" -> 0.017453292519943295, "_rpm" -> 0.10471975511965977)
		implicit val ordering: Ordering[AngularVelocity] = Quantity.orderingOf[AngularVelocity]
	}

	class Torque(x:Double) extends Quantity(x) with Addable with Multipliable[Torque] with Comparable {
		type Impl = Torque
		def build(x:Double) = new Torque(x)
		def baseUnits = "_kg_m2__s2__rad"
		def mainUnit = "_J__rad"
		def allUnits = Torque.allUnits
	}
	object Torque {
		val allUnits = Map[String, Double]("_J__rad" -> 1.0, "_N_m__rad" -> 1.0)
		implicit val ordering: Ordering[Torque] = Quantity.orderingOf[Torque]
	}

	class Cycles(x:Double) extends Quantity(x) with Addable with Multipliable[Cycles] with Comparable {
		type Impl = Cycles
		def build(x:Double) = new Cycles(x)
		def baseUnits = "_cycles"
		def mainUnit = "_cycles"
		def allUnits = Cycles.allUnits
	}
	object Cycles {
		val allUnits = Map[String, Double]("_cycles" -> 1.0)
		implicit val ordering: Ordering[Cycles] = Quantity.orderingOf[Cycles]
	}

	class Decays(x:Double) extends Quantity(x) with Addable with Multipliable[Decays] with Comparable {
		type Impl = Decays
		def build(x:Double) = new Decays(x)
		def baseUnits = "_decays"
		def mainUnit = "_decays"
		def allUnits = Decays.allUnits
	}
	object Decays {
		val allUnits = Map[String, Double]("_decays" -> 1.0)
		implicit val ordering: Ordering[Decays] = Quantity.orderingOf[Decays]
	}

	// unit methods on numbers, e.g. 5.0._m

	implicit class UnitSyntax(x: Double) extends DimDouble(x) {
		def _m: Length = new Length(x * 1.0)
		def _km: Length = new Length(x * 1000.0)
		def _cm: Length = new Length(x * 0.01)
		def _mm: Length = new Length(x * 0.001)
		def _kg: Mass = new Mass(x * 1.0)
		def _tonne: Mass = new Mass(x * 1000.0)
		def _gram: Mass = new Mass(x * 0.001)
		def _second: Time = new Time(x * 1.0)
		def _s: Time = new Time(x * 1.0)
		def _hour: Time = new Time(x * 3600.0)
		def _sec: Time = new Time(x * 1.0)
		def _min: Time = new Time(x * 60.0)
		def _A: ElectricCurrent = new ElectricCurrent(x * 1.0)
		def _K: Temperature = new Temperature(x * 1.0)
		def _degC: Temperature = new Temperature(x * 1.0 + 273.15)
		def _cd: LumIntensity = new LumIntensity(x * 1.0)
		def _mol: ChemicalAmount = new ChemicalAmount(x * 1.0)
		def _scalar: Scalar = new Scalar(x * 1.0)
		def _Hz: Frequency = new Frequency(x * 1.0)
		def _rad: Angle = new Angle(x * 1.0)
		def _degree: Angle = new Angle(x * 0.017453292519943295)
		def _sr: SolidAngle = new SolidAngle(x * 1.0)
		def _N: Force = new Force(x * 1.0)
		def _Pa: Pressure = new Pressure(x * 1.0)
		def _N__m2: Pressure = new Pressure(x * 1.0)
		def _kPa: Pressure = new Pressure(x * 1000.0)
		def _N_m: Energy = new Energy(x * 1.0)
		def _C_V: Energy = new Energy(x * 1.0)
		def _J: Energy = new Energy(x * 1.0)
		def _kWh: Energy = new Energy(x * 3600000.0)
		def _W_s: Energy = new Energy(x * 1.0)
		def _W: Power = new Power(x * 1.0)
		def _J__s: Power = new Power(x * 1.0)
		def _V_A: Power = new Power(x * 1.0)
		def _kW: Power = new Power(x * 1000.0)
		def _C: ElectricCharge = new ElectricCharge(x * 1.0)
		def _V: Voltage = new Voltage(x * 1.0)
		def _W__A: Voltage = new Voltage(x * 1.0)
		def _J__C: Voltage = new Voltage(x * 1.0)
		def _F: Capacitance = new Capacitance(x * 1.0)
		def _C__V: Capacitance = new Capacitance(x * 1.0)
		def _ohm: Resistance = new Resistance(x * 1.0)
		def _V__A: Resistance = new Resistance(x * 1.0)
		def _S: Conductance = new Conductance(x * 1.0)
		def __ohm: Conductance = new Conductance(x * 1.0)
		def _A__V: Conductance = new Conductance(x * 1.0)
		def _Wb: MagneticFlux = new MagneticFlux(x * 1.0)
		def _J__A: MagneticFlux = new MagneticFlux(x * 1.0)
		def _T: MagneticFluxDensity = new MagneticFluxDensity(x * 1.0)
		def _H: Inductance = new Inductance(x * 1.0)
		def _lm: LuminousFlux = new LuminousFlux(x * 1.0)
		def _cd_sr: LuminousFlux = new LuminousFlux(x * 1.0)
		def _lx: Illuminance = new Illuminance(x * 1.0)
		def _lm__m2: Illuminance = new Illuminance(x * 1.0)
		def _Bq: Radioactivity = new Radioactivity(x * 1.0)
		def _Gy: AbsorbedDose = new AbsorbedDose(x * 1.0)
		def _J__kg: AbsorbedDose = new AbsorbedDose(x * 1.0)
		def _Sv: EquivalentDose = new EquivalentDose(x * 1.0)
		def _kat: CatalyticActivity = new CatalyticActivity(x * 1.0)
		def _m2: Area = new Area(x * 1.0)
		def _m3: Volume = new Volume(x * 1.0)
		def _L: Volume = new Volume(x * 0.001)
		def _mL: Volume = new Volume(x * 1.0E-6)
		def _m__s: Speed = new Speed(x * 1.0)
		def _km__hour: Speed = new Speed(x * 0.2777777777777778)
		def _km__h: Speed = new Speed(x * 0.2777777777777778)
		def _m__s2: Acceleration = new Acceleration(x * 1.0)
		def _m2__s2: SpeedSquared = new SpeedSquared(x * 1.0)
		def _kg__m3: Density = new Density(x * 1.0)
		def _gram__cm3: Density = new Density(x * 1000.0)
		def _kg_m__s: Momentum = new Momentum(x * 1.0)
		def _N_s: Momentum = new Momentum(x * 1.0)
		def _rad__s: AngularVelocity = new AngularVelocity(x * 1.0)
		def _degree__s: AngularVelocity = new AngularVelocity(x * 0.017453292519943295)
		def _rpm: AngularVelocity = new AngularVelocity(x * 0.10471975511965977)
		def _J__rad: Torque = new Torque(x * 1.0)
		def _N_m__rad: Torque = new Torque(x * 1.0)
		def _cycles: Cycles = new Cycles(x * 1.0)
		def _decays: Decays = new Decays(x * 1.0)
	}

	// Implicits for Dimensional Operations

	implicit def Length_x_Length(a:Length, b:Length): Area = new Area(a.x * b.x)
	implicit def Area_d_Length(a:Area, b:Length, op:Null): Length = new Length(a.x / b.x)
	implicit def sqroot(a: Area, op:SquareRoot.type): Length = new Length(scala.math.sqrt(a.x))

	implicit def Area_x_Length(a:Area, b:Length): Volume = new Volume(a.x * b.x)
	implicit def Length_x_Area(a:Length, b:Area): Volume = new Volume(a.x * b.x)
	implicit def Volume_d_Area(a:Volume, b:Area, op:Null): Length = new Length(a.x / b.x)
	implicit def Volume_d_Length(a:Volume, b:Length, op:Null): Area = new Area(a.x / b.x)

	implicit def Speed_x_Time(a:Speed, b:Time): Length = new Length(a.x * b.x)
	implicit def Time_x_Speed(a:Time, b:Speed): Length = new Length(a.x * b.x)
	implicit def Length_d_Speed(a:Length, b:Speed, op:Null): Time = new Time(a.x / b.x)
	implicit def Length_d_Time(a:Length, b:Time, op:Null): Speed = new Speed(a.x / b.x)

	implicit def Acceleration_x_Time(a:Acceleration, b:Time): Speed = new Speed(a.x * b.x)
	implicit def Time_x_Acceleration(a:Time, b:Acceleration): Speed = new Speed(a.x * b.x)
	implicit def Speed_d_Acceleration(a:Speed, b:Acceleration, op:Null): Time = new Time(a.x / b.x)
	implicit def Speed_d_Time(a:Speed, b:Time, op:Null): Acceleration = new Acceleration(a.x / b.x)

	implicit def Speed_x_Speed(a:Speed, b:Speed): SpeedSquared = new SpeedSquared(a.x * b.x)
	implicit def SpeedSquared_d_Speed(a:SpeedSquared, b:Speed, op:Null): Speed = new Speed(a.x / b.x)
	implicit def sqroot(a: SpeedSquared, op:SquareRoot.type): Speed = new Speed(scala.math.sqrt(a.x))

	implicit def Mass_x_Acceleration(a:Mass, b:Acceleration): Force = new Force(a.x * b.x)
	implicit def Acceleration_x_Mass(a:Acceleration, b:Mass): Force = new Force(a.x * b.x)
	implicit def Force_d_Mass(a:Force, b:Mass, op:Null): Acceleration = new Acceleration(a.x / b.x)
	implicit def Force_d_Acceleration(a:Force, b:Acceleration, op:Null): Mass = new Mass(a.x / b.x)

	implicit def Force_x_Speed(a:Force, b:Speed): Power = new Power(a.x * b.x)
	implicit def Speed_x_Force(a:Speed, b:Force): Power = new Power(a.x * b.x)
	implicit def Power_d_Force(a:Power, b:Force, op:Null): Speed = new Speed(a.x / b.x)
	implicit def Power_d_Speed(a:Power, b:Speed, op:Null): Force = new Force(a.x / b.x)

	implicit def Voltage_x_ElectricCurrent(a:Voltage, b:ElectricCurrent): Power = new Power(a.x * b.x)
	implicit def ElectricCurrent_x_Voltage(a:ElectricCurrent, b:Voltage): Power = new Power(a.x * b.x)
	implicit def Power_d_Voltage(a:Power, b:Voltage, op:Null): ElectricCurrent = new ElectricCurrent(a.x / b.x)
	implicit def Power_d_ElectricCurrent(a:Power, b:ElectricCurrent, op:Null): Voltage = new Voltage(a.x / b.x)

	implicit def ElectricCurrent_x_Resistance(a:ElectricCurrent, b:Resistance): Voltage = new Voltage(a.x * b.x)
	implicit def Resistance_x_ElectricCurrent(a:Resistance, b:ElectricCurrent): Voltage = new Voltage(a.x * b.x)
	implicit def Voltage_d_ElectricCurrent(a:Voltage, b:ElectricCurrent, op:Null): Resistance = new Resistance(a.x / b.x)
	implicit def Voltage_d_Resistance(a:Voltage, b:Resistance, op:Null): ElectricCurrent = new ElectricCurrent(a.x / b.x)

	implicit def Power_x_Time(a:Power, b:Time): Energy = new Energy(a.x * b.x)
	implicit def Time_x_Power(a:Time, b:Power): Energy = new Energy(a.x * b.x)
	implicit def Energy_d_Power(a:Energy, b:Power, op:Null): Time = new Time(a.x / b.x)
	implicit def Energy_d_Time(a:Energy, b:Time, op:Null): Power = new Power(a.x / b.x)

	implicit def Mass_x_SpeedSquared(a:Mass, b:SpeedSquared): Energy = new Energy(a.x * b.x)
	implicit def SpeedSquared_x_Mass(a:SpeedSquared, b:Mass): Energy = new Energy(a.x * b.x)
	implicit def Energy_d_Mass(a:Energy, b:Mass, op:Null): SpeedSquared = new SpeedSquared(a.x / b.x)
	implicit def Energy_d_SpeedSquared(a:Energy, b:SpeedSquared, op:Null): Mass = new Mass(a.x / b.x)

	implicit def Force_x_Length(a:Force, b:Length): Energy = new Energy(a.x * b.x)
	implicit def Length_x_Force(a:Length, b:Force): Energy = new Energy(a.x * b.x)
	implicit def Energy_d_Force(a:Energy, b:Force, op:Null): Length = new Length(a.x / b.x)
	implicit def Energy_d_Length(a:Energy, b:Length, op:Null): Force = new Force(a.x / b.x)

	implicit def Pressure_x_Volume(a:Pressure, b:Volume): Energy = new Energy(a.x * b.x)
	implicit def Volume_x_Pressure(a:Volume, b:Pressure): Energy = new Energy(a.x * b.x)
	implicit def Energy_d_Pressure(a:Energy, b:Pressure, op:Null): Volume = new Volume(a.x / b.x)
	implicit def Energy_d_Volume(a:Energy, b:Volume, op:Null): Pressure = new Pressure(a.x / b.x)

	implicit def Pressure_x_Area(a:Pressure, b:Area): Force = new Force(a.x * b.x)
	implicit def Area_x_Pressure(a:Area, b:Pressure): Force = new Force(a.x * b.x)
	implicit def Force_d_Pressure(a:Force, b:Pressure, op:Null): Area = new Area(a.x / b.x)
	implicit def Force_d_Area(a:Force, b:Area, op:Null): Pressure = new Pressure(a.x / b.x)

	implicit def Length_x_Frequency(a:Length, b:Frequency): Speed = new Speed(a.x * b.x)
	implicit def Frequency_x_Length(a:Frequency, b:Length): Speed = new Speed(a.x * b.x)
	implicit def Speed_d_Length(a:Speed, b:Length, op:Null): Frequency = new Frequency(a.x / b.x)
	implicit def Speed_d_Frequency(a:Speed, b:Frequency, op:Null): Length = new Length(a.x / b.x)

	implicit def Acceleration_x_Length(a:Acceleration, b:Length): SpeedSquared = new SpeedSquared(a.x * b.x)
	implicit def Length_x_Acceleration(a:Length, b:Acceleration): SpeedSquared = new SpeedSquared(a.x * b.x)
	implicit def SpeedSquared_d_Acceleration(a:SpeedSquared, b:Acceleration, op:Null): Length = new Length(a.x / b.x)
	implicit def SpeedSquared_d_Length(a:SpeedSquared, b:Length, op:Null): Acceleration = new Acceleration(a.x / b.x)

	implicit def ElectricCurrent_x_Time(a:ElectricCurrent, b:Time): ElectricCharge = new ElectricCharge(a.x * b.x)
	implicit def Time_x_ElectricCurrent(a:Time, b:ElectricCurrent): ElectricCharge = new ElectricCharge(a.x * b.x)
	implicit def ElectricCharge_d_ElectricCurrent(a:ElectricCharge, b:ElectricCurrent, op:Null): Time = new Time(a.x / b.x)
	implicit def ElectricCharge_d_Time(a:ElectricCharge, b:Time, op:Null): ElectricCurrent = new ElectricCurrent(a.x / b.x)

	implicit def Capacitance_x_Voltage(a:Capacitance, b:Voltage): ElectricCharge = new ElectricCharge(a.x * b.x)
	implicit def Voltage_x_Capacitance(a:Voltage, b:Capacitance): ElectricCharge = new ElectricCharge(a.x * b.x)
	implicit def ElectricCharge_d_Capacitance(a:ElectricCharge, b:Capacitance, op:Null): Voltage = new Voltage(a.x / b.x)
	implicit def ElectricCharge_d_Voltage(a:ElectricCharge, b:Voltage, op:Null): Capacitance = new Capacitance(a.x / b.x)

	implicit def Conductance_x_Voltage(a:Conductance, b:Voltage): ElectricCurrent = new ElectricCurrent(a.x * b.x)
	implicit def Voltage_x_Conductance(a:Voltage, b:Conductance): ElectricCurrent = new ElectricCurrent(a.x * b.x)
	implicit def ElectricCurrent_d_Conductance(a:ElectricCurrent, b:Conductance, op:Null): Voltage = new Voltage(a.x / b.x)
	implicit def ElectricCurrent_d_Voltage(a:ElectricCurrent, b:Voltage, op:Null): Conductance = new Conductance(a.x / b.x)

	implicit def ElectricCharge_x_Voltage(a:ElectricCharge, b:Voltage): Energy = new Energy(a.x * b.x)
	implicit def Voltage_x_ElectricCharge(a:Voltage, b:ElectricCharge): Energy = new Energy(a.x * b.x)
	implicit def Energy_d_ElectricCharge(a:Energy, b:ElectricCharge, op:Null): Voltage = new Voltage(a.x / b.x)
	implicit def Energy_d_Voltage(a:Energy, b:Voltage, op:Null): ElectricCharge = new ElectricCharge(a.x / b.x)

	implicit def Voltage_x_Time(a:Voltage, b:Time): MagneticFlux = new MagneticFlux(a.x * b.x)
	implicit def Time_x_Voltage(a:Time, b:Voltage): MagneticFlux = new MagneticFlux(a.x * b.x)
	implicit def MagneticFlux_d_Voltage(a:MagneticFlux, b:Voltage, op:Null): Time = new Time(a.x / b.x)
	implicit def MagneticFlux_d_Time(a:MagneticFlux, b:Time, op:Null): Voltage = new Voltage(a.x / b.x)

	implicit def MagneticFluxDensity_x_Area(a:MagneticFluxDensity, b:Area): MagneticFlux = new MagneticFlux(a.x * b.x)
	implicit def Area_x_MagneticFluxDensity(a:Area, b:MagneticFluxDensity): MagneticFlux = new MagneticFlux(a.x * b.x)
	implicit def MagneticFlux_d_MagneticFluxDensity(a:MagneticFlux, b:MagneticFluxDensity, op:Null): Area = new Area(a.x / b.x)
	implicit def MagneticFlux_d_Area(a:MagneticFlux, b:Area, op:Null): MagneticFluxDensity = new MagneticFluxDensity(a.x / b.x)

	implicit def Inductance_x_ElectricCurrent(a:Inductance, b:ElectricCurrent): MagneticFlux = new MagneticFlux(a.x * b.x)
	implicit def ElectricCurrent_x_Inductance(a:ElectricCurrent, b:Inductance): MagneticFlux = new MagneticFlux(a.x * b.x)
	implicit def MagneticFlux_d_Inductance(a:MagneticFlux, b:Inductance, op:Null): ElectricCurrent = new ElectricCurrent(a.x / b.x)
	implicit def MagneticFlux_d_ElectricCurrent(a:MagneticFlux, b:ElectricCurrent, op:Null): Inductance = new Inductance(a.x / b.x)

	implicit def Density_x_Volume(a:Density, b:Volume): Mass = new Mass(a.x * b.x)
	implicit def Volume_x_Density(a:Volume, b:Density): Mass = new Mass(a.x * b.x)
	implicit def Mass_d_Density(a:Mass, b:Density, op:Null): Volume = new Volume(a.x / b.x)
	implicit def Mass_d_Volume(a:Mass, b:Volume, op:Null): Density = new Density(a.x / b.x)

	implicit def Mass_x_Speed(a:Mass, b:Speed): Momentum = new Momentum(a.x * b.x)
	implicit def Speed_x_Mass(a:Speed, b:Mass): Momentum = new Momentum(a.x * b.x)
	implicit def Momentum_d_Mass(a:Momentum, b:Mass, op:Null): Speed = new Speed(a.x / b.x)
	implicit def Momentum_d_Speed(a:Momentum, b:Speed, op:Null): Mass = new Mass(a.x / b.x)

	implicit def Force_x_Time(a:Force, b:Time): Momentum = new Momentum(a.x * b.x)
	implicit def Time_x_Force(a:Time, b:Force): Momentum = new Momentum(a.x * b.x)
	implicit def Momentum_d_Force(a:Momentum, b:Force, op:Null): Time = new Time(a.x / b.x)
	implicit def Momentum_d_Time(a:Momentum, b:Time, op:Null): Force = new Force(a.x / b.x)

	implicit def AngularVelocity_x_Time(a:AngularVelocity, b:Time): Angle = new Angle(a.x * b.x)
	implicit def Time_x_AngularVelocity(a:Time, b:AngularVelocity): Angle = new Angle(a.x * b.x)
	implicit def Angle_d_AngularVelocity(a:Angle, b:AngularVelocity, op:Null): Time = new Time(a.x / b.x)
	implicit def Angle_d_Time(a:Angle, b:Time, op:Null): AngularVelocity = new AngularVelocity(a.x / b.x)

	implicit def Torque_x_Angle(a:Torque, b:Angle): Energy = new Energy(a.x * b.x)
	implicit def Angle_x_Torque(a:Angle, b:Torque): Energy = new Energy(a.x * b.x)
	implicit def Energy_d_Torque(a:Energy, b:Torque, op:Null): Angle = new Angle(a.x / b.x)
	implicit def Energy_d_Angle(a:Energy, b:Angle, op:Null): Torque = new Torque(a.x / b.x)

	implicit def Torque_x_AngularVelocity(a:Torque, b:AngularVelocity): Power = new Power(a.x * b.x)
	implicit def AngularVelocity_x_Torque(a:AngularVelocity, b:Torque): Power = new Power(a.x * b.x)
	implicit def Power_d_Torque(a:Power, b:Torque, op:Null): AngularVelocity = new AngularVelocity(a.x / b.x)
	implicit def Power_d_AngularVelocity(a:Power, b:AngularVelocity, op:Null): Torque = new Torque(a.x / b.x)

	implicit def Frequency_x_Time(a:Frequency, b:Time): Cycles = new Cycles(a.x * b.x)
	implicit def Time_x_Frequency(a:Time, b:Frequency): Cycles = new Cycles(a.x * b.x)
	implicit def Cycles_d_Frequency(a:Cycles, b:Frequency, op:Null): Time = new Time(a.x / b.x)
	implicit def Cycles_d_Time(a:Cycles, b:Time, op:Null): Frequency = new Frequency(a.x / b.x)

	implicit def Radioactivity_x_Time(a:Radioactivity, b:Time): Decays = new Decays(a.x * b.x)
	implicit def Time_x_Radioactivity(a:Time, b:Radioactivity): Decays = new Decays(a.x * b.x)
	implicit def Decays_d_Radioactivity(a:Decays, b:Radioactivity, op:Null): Time = new Time(a.x / b.x)
	implicit def Decays_d_Time(a:Decays, b:Time, op:Null): Radioactivity = new Radioactivity(a.x / b.x)

	implicit def Double_d_Time(a:Double, b:Time, op:Null): Frequency = new Frequency(a / b.x)
	implicit def Double_d_Frequency(a:Double, b:Frequency, op:Null): Time = new Time(a / b.x)

	implicit def Double_d_Resistance(a:Double, b:Resistance, op:Null): Conductance = new Conductance(a / b.x)
	implicit def Double_d_Conductance(a:Double, b:Conductance, op:Null): Resistance = new Resistance(a / b.x)

}

