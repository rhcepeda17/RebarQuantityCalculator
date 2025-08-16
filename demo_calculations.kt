import kotlin.math.*

fun main() {
    println("=== Rebar Quantity Calculator Demo ===\n")
    
    // Demo 1: Longitudinal Calculations
    println("1. Longitudinal Calculations")
    println("   Input: Area = 1000 mm², Diameter = 12 mm")
    val area = 1000.0
    val diameter = 12.0
    val longitudinalResult = ceil(area / (0.25 * PI * diameter.pow(2))).toInt()
    println("   Result: ${longitudinalResult}T${diameter}\n")
    
    // Demo 2: Shear Calculations
    println("2. Shear Calculations")
    println("   Input: Area = 500 mm², Diameter = 10 mm, Leg = 100 mm")
    val areaS = 500.0
    val diameterS = 10.0
    val leg = 100.0
    val shearResult = (0.25 * PI * diameterS.pow(2) * leg * 1000) / areaS
    val roundedShearResult = (floor(shearResult / 10) * 10).toInt()
    println("   Result: ${leg}L-T${diameterS}/${roundedShearResult}\n")
    
    // Demo 3: Unit Weight Calculations
    println("3. Unit Weight Calculations")
    println("   Input: Diameter = 16 mm")
    val diameter3 = 16.0
    val unitWeightResult = round((diameter3.pow(2) / 162) * 1000) / 1000
    println("   Result: $unitWeightResult kg/m\n")
    
    // Demo 4: Combined Shear Calculations
    println("4. Combined Shear Calculations")
    println("   Input: Spacing1 = 200 mm, Spacing2 = 150 mm")
    println("         Dia1 = 12 mm, Dia2 = 10 mm, Dia3 = 8 mm")
    println("         Leg1 = 100 mm, Leg2 = 80 mm, Leg3 = 60 mm")
    val spacing1 = 200.0
    val spacing2 = 150.0
    val dia1 = 12.0
    val dia2 = 10.0
    val dia3 = 8.0
    val leg1 = 100.0
    val leg2 = 80.0
    val leg3 = 60.0
    
    val result1 = (0.25 * PI * dia1.pow(2) * leg1) / (spacing1 / 1000)
    val result2 = (0.25 * PI * dia2.pow(2) * leg2) / (spacing2 / 1000)
    val result3 = (0.25 * PI * dia3.pow(2) * leg3 * 1000) / (result1 + result2)
    val roundedCombinedResult = (floor(result3 / 10) * 10).toInt()
    println("   Result: ${leg3}L-T${dia3}/${roundedCombinedResult}\n")
    
    // Demo 5: Rebar Area Calculations
    println("5. Rebar Area Calculations")
    println("   Input: Diameter = 20 mm, Quantity = 4")
    val cbDia = 20.0
    val qty = 4.0
    val rebarAreaResult = round((0.25 * PI * cbDia.pow(2) * qty) * 100) / 100
    println("   Result: $rebarAreaResult mm²\n")
    
    // Demo 6: Area Per Length Calculations
    println("6. Area Per Length Calculations")
    println("   Input: Area = 2000 mm², Length = 5 m")
    val tbArea5 = 2000.0
    val tbLength = 5.0
    val areaPerLengthResult = round((tbArea5 / tbLength) * 100) / 100
    println("   Result: $areaPerLengthResult mm²/m\n")
    
    // Demo 7: Wall Spacing Calculations
    println("7. Wall Spacing Calculations")
    println("   Input: Diameter = 12 mm, Area = 300 mm²")
    val cmbDiameter = 12.0
    val txtRebarS = 300.0
    val wallSpacingResult = floor((0.25 * PI * cmbDiameter.pow(2)) / txtRebarS).toInt()
    println("   Result: $wallSpacingResult mm\n")
    
    println("=== Demo Complete ===")
}
