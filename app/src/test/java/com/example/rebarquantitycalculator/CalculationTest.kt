package com.example.rebarquantitycalculator

import kotlin.math.*
import org.junit.Test
import org.junit.Assert.*

class CalculationTest {
    
    @Test
    fun testLongitudinalCalculation() {
        // Test case: Area = 1000 mm², Diameter = 12 mm
        val area = 1000.0
        val diameter = 12.0
        val expected = ceil(area / (0.25 * PI * diameter.pow(2))).toInt()
        
        assertEquals(9, expected) // Expected result: 9T12
    }
    
    @Test
    fun testShearCalculation() {
        // Test case: Area = 500 mm², Diameter = 10 mm, Leg = 100 mm
        val area = 500.0
        val diameter = 10.0
        val leg = 100.0
        val result1 = (0.25 * PI * diameter.pow(2) * leg * 1000) / area
        val expected = (floor(result1 / 10) * 10).toInt()
        
        assertEquals(150, expected) // Expected result: 100L-T10/150
    }
    
    @Test
    fun testUnitWeightCalculation() {
        // Test case: Diameter = 16 mm
        val diameter = 16.0
        val expected = round((diameter.pow(2) / 162) * 1000) / 1000
        
        assertEquals(1.58, expected, 0.01) // Expected result: 1.58 kg/m
    }
    
    @Test
    fun testRebarAreaCalculation() {
        // Test case: Diameter = 20 mm, Quantity = 4
        val diameter = 20.0
        val qty = 4.0
        val expected = round((0.25 * PI * diameter.pow(2) * qty) * 100) / 100
        
        assertEquals(1256.64, expected, 0.01) // Expected result: 1256.64 mm²
    }
    
    @Test
    fun testAreaPerLengthCalculation() {
        // Test case: Area = 2000 mm², Length = 5 m
        val area = 2000.0
        val length = 5.0
        val expected = round((area / length) * 100) / 100
        
        assertEquals(400.0, expected, 0.01) // Expected result: 400.0 mm²/m
    }
    
    @Test
    fun testWallSpacingCalculation() {
        // Test case: Diameter = 12 mm, Area = 300 mm²
        val diameter = 12.0
        val area = 300.0
        val expected = floor((0.25 * PI * diameter.pow(2)) / area).toInt()
        
        assertEquals(113, expected) // Expected result: 113 mm
    }
}
