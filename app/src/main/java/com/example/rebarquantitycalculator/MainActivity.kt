package com.example.rebarquantitycalculator

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.*
import android.widget.ImageButton
import android.widget.ScrollView
import android.widget.LinearLayout
import android.util.Log
import android.view.View

class MainActivity : AppCompatActivity() {
    
    // UI elements for Longitudinal calculations
    private lateinit var areaInput: EditText
    private lateinit var diameterInput: EditText
    private lateinit var resultOutput: TextView
    
    // UI elements for Shear calculations
    private lateinit var areaSInput: EditText
    private lateinit var diameterSInput: EditText
    private lateinit var legInput: EditText
    private lateinit var result1Output: TextView
    
    // UI elements for Unit Weight calculations
    private lateinit var diameter3Input: EditText
    private lateinit var result3Output: TextView
    
    // UI elements for Combined Shear calculations
    private lateinit var spacing1Input: EditText
    private lateinit var spacing2Input: EditText
    private lateinit var dia1Input: EditText
    private lateinit var dia2Input: EditText
    private lateinit var dia3Input: EditText
    private lateinit var leg1Input: EditText
    private lateinit var leg2Input: EditText
    private lateinit var leg3Input: EditText
    private lateinit var result2Output: TextView
    
    // UI elements for Rebar Area calculations
    private lateinit var cbDiaRebarAreaInput: EditText
    private lateinit var tbQtyRebarAreaInput: EditText
    private lateinit var lblRebarAreaOutput: TextView
    
    // UI elements for Area Per Length calculations
    private lateinit var tbArea5Input: EditText
    private lateinit var tbLengthInput: EditText
    private lateinit var lblResultAreaOutput: TextView
    
    // UI elements for Wall Spacing calculations
    private lateinit var cmbDiameterSpacingInput: EditText
    private lateinit var txtRebarSInput: EditText
    private lateinit var lblSpacingWallOutput: TextView
    
    // UI elements for collapse/expand functionality
    private lateinit var collapseButton: ImageButton
    private lateinit var scrollableContent: ScrollView
    private var isAppExpanded = true
    
    // Section collapse buttons
    private lateinit var btnCollapseLongitudinal: ImageButton
    private lateinit var btnCollapseShear: ImageButton
    private lateinit var btnCollapseUnitWeight: ImageButton
    private lateinit var btnCollapseCombinedShear: ImageButton
    private lateinit var btnCollapseRebarArea: ImageButton
    private lateinit var btnCollapseAreaPerLength: ImageButton
    private lateinit var btnCollapseWallSpacing: ImageButton
    
    // Section content views
    private lateinit var contentLongitudinal: LinearLayout
    private lateinit var contentShear: LinearLayout
    private lateinit var contentUnitWeight: LinearLayout
    private lateinit var contentCombinedShear: LinearLayout
    private lateinit var contentRebarArea: LinearLayout
    private lateinit var contentAreaPerLength: LinearLayout
    private lateinit var contentWallSpacing: LinearLayout
    
    // Section states
    private var isLongitudinalExpanded = false
    private var isShearExpanded = false
    private var isUnitWeightExpanded = false
    private var isCombinedShearExpanded = false
    private var isRebarAreaExpanded = false
    private var isAreaPerLengthExpanded = false
    private var isWallSpacingExpanded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initializeViews()
        setupTextWatchers()
        setOriginalValues()
        
        // Restore app state if it was saved
        if (savedInstanceState != null) {
            isAppExpanded = savedInstanceState.getBoolean("isAppExpanded", false)
            if (!isAppExpanded) {
                collapseApp()
            }
            
            // Restore section states
            isLongitudinalExpanded = savedInstanceState.getBoolean("isLongitudinalExpanded", false)
            isShearExpanded = savedInstanceState.getBoolean("isShearExpanded", false)
            isUnitWeightExpanded = savedInstanceState.getBoolean("isUnitWeightExpanded", false)
            isCombinedShearExpanded = savedInstanceState.getBoolean("isCombinedShearExpanded", false)
            isRebarAreaExpanded = savedInstanceState.getBoolean("isRebarAreaExpanded", false)
            isAreaPerLengthExpanded = savedInstanceState.getBoolean("isAreaPerLengthExpanded", false)
            isWallSpacingExpanded = savedInstanceState.getBoolean("isWallSpacingExpanded", false)
            
            // Apply saved states
            applySectionStates()
        } else {
            // If no saved state, start with all sections collapsed
            applyDefaultCollapsedState()
        }
    }
    
    private fun applyDefaultCollapsedState() {
        // Start with all sections collapsed
        contentLongitudinal.visibility = View.GONE
        contentShear.visibility = View.GONE
        contentUnitWeight.visibility = View.GONE
        contentCombinedShear.visibility = View.GONE
        contentRebarArea.visibility = View.GONE
        contentAreaPerLength.visibility = View.GONE
        contentWallSpacing.visibility = View.GONE
        
        // Set all buttons to expand state
        btnCollapseLongitudinal.setImageResource(R.drawable.ic_section_expand)
        btnCollapseShear.setImageResource(R.drawable.ic_section_expand)
        btnCollapseUnitWeight.setImageResource(R.drawable.ic_section_expand)
        btnCollapseCombinedShear.setImageResource(R.drawable.ic_section_expand)
        btnCollapseRebarArea.setImageResource(R.drawable.ic_section_expand)
        btnCollapseAreaPerLength.setImageResource(R.drawable.ic_section_expand)
        btnCollapseWallSpacing.setImageResource(R.drawable.ic_section_expand)
        
        // Start with app collapsed
        isAppExpanded = false
        collapseApp()
    }
    
    private fun applySectionStates() {
        // Apply saved section states
        if (!isLongitudinalExpanded) {
            contentLongitudinal.visibility = View.GONE
            btnCollapseLongitudinal.setImageResource(R.drawable.ic_section_expand)
        } else {
            contentLongitudinal.visibility = View.VISIBLE
            btnCollapseLongitudinal.setImageResource(R.drawable.ic_section_collapse)
        }
        
        if (!isShearExpanded) {
            contentShear.visibility = View.GONE
            btnCollapseShear.setImageResource(R.drawable.ic_section_expand)
        } else {
            contentShear.visibility = View.VISIBLE
            btnCollapseShear.setImageResource(R.drawable.ic_section_collapse)
        }
        
        if (!isUnitWeightExpanded) {
            contentUnitWeight.visibility = View.GONE
            btnCollapseUnitWeight.setImageResource(R.drawable.ic_section_expand)
        } else {
            contentUnitWeight.visibility = View.VISIBLE
            btnCollapseUnitWeight.setImageResource(R.drawable.ic_section_collapse)
        }
        
        if (!isCombinedShearExpanded) {
            contentCombinedShear.visibility = View.GONE
            btnCollapseCombinedShear.setImageResource(R.drawable.ic_section_expand)
        } else {
            contentCombinedShear.visibility = View.VISIBLE
            btnCollapseCombinedShear.setImageResource(R.drawable.ic_section_collapse)
        }
        
        if (!isRebarAreaExpanded) {
            contentRebarArea.visibility = View.GONE
            btnCollapseRebarArea.setImageResource(R.drawable.ic_section_expand)
        } else {
            contentRebarArea.visibility = View.VISIBLE
            btnCollapseRebarArea.setImageResource(R.drawable.ic_section_collapse)
        }
        
        if (!isAreaPerLengthExpanded) {
            contentAreaPerLength.visibility = View.GONE
            btnCollapseAreaPerLength.setImageResource(R.drawable.ic_section_expand)
        } else {
            contentAreaPerLength.visibility = View.VISIBLE
            btnCollapseAreaPerLength.setImageResource(R.drawable.ic_section_collapse)
        }
        
        if (!isWallSpacingExpanded) {
            contentWallSpacing.visibility = View.GONE
            btnCollapseWallSpacing.setImageResource(R.drawable.ic_section_expand)
        } else {
            contentWallSpacing.visibility = View.VISIBLE
            btnCollapseWallSpacing.setImageResource(R.drawable.ic_section_collapse)
        }
    }
    
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("isAppExpanded", isAppExpanded)
        
        // Save section states
        outState.putBoolean("isLongitudinalExpanded", isLongitudinalExpanded)
        outState.putBoolean("isShearExpanded", isShearExpanded)
        outState.putBoolean("isUnitWeightExpanded", isUnitWeightExpanded)
        outState.putBoolean("isCombinedShearExpanded", isCombinedShearExpanded)
        outState.putBoolean("isRebarAreaExpanded", isRebarAreaExpanded)
        outState.putBoolean("isAreaPerLengthExpanded", isAreaPerLengthExpanded)
        outState.putBoolean("isWallSpacingExpanded", isWallSpacingExpanded)
    }
    
    private fun initializeViews() {
        // Initialize Longitudinal calculation views
        areaInput = findViewById(R.id.area_input)
        diameterInput = findViewById(R.id.diameter_input)
        resultOutput = findViewById(R.id.result_output)
        
        // Initialize Shear calculation views
        areaSInput = findViewById(R.id.area_s_input)
        diameterSInput = findViewById(R.id.diameter_s_input)
        legInput = findViewById(R.id.leg_input)
        result1Output = findViewById(R.id.result1_output)
        
        // Initialize Unit Weight calculation views
        diameter3Input = findViewById(R.id.diameter3_input)
        result3Output = findViewById(R.id.result3_output)
        
        // Initialize Combined Shear calculation views
        spacing1Input = findViewById(R.id.spacing1_input)
        spacing2Input = findViewById(R.id.spacing2_input)
        dia1Input = findViewById(R.id.dia1_input)
        dia2Input = findViewById(R.id.dia2_input)
        dia3Input = findViewById(R.id.dia3_input)
        leg1Input = findViewById(R.id.leg1_input)
        leg2Input = findViewById(R.id.leg2_input)
        leg3Input = findViewById(R.id.leg3_input)
        result2Output = findViewById(R.id.result2_output)
        
        // Initialize Rebar Area calculation views
        cbDiaRebarAreaInput = findViewById(R.id.cb_dia_rebar_area_input)
        tbQtyRebarAreaInput = findViewById(R.id.tb_qty_rebar_area_input)
        lblRebarAreaOutput = findViewById(R.id.lbl_rebar_area_output)
        
        // Initialize Area Per Length calculation views
        tbArea5Input = findViewById(R.id.tb_area5_input)
        tbLengthInput = findViewById(R.id.tb_length_input)
        lblResultAreaOutput = findViewById(R.id.lbl_result_area_output)
        
        // Initialize Wall Spacing calculation views
        cmbDiameterSpacingInput = findViewById(R.id.cmb_diameter_spacing_input)
        txtRebarSInput = findViewById(R.id.txt_rebar_s_input)
        lblSpacingWallOutput = findViewById(R.id.lbl_spacing_wall_output)
        
        // Initialize collapse/expand functionality views
        collapseButton = findViewById(R.id.collapse_button)
        scrollableContent = findViewById(R.id.scrollable_content)
        
        // Initialize section collapse buttons and content views
        btnCollapseLongitudinal = findViewById(R.id.btn_collapse_longitudinal)
        btnCollapseShear = findViewById(R.id.btn_collapse_shear)
        btnCollapseUnitWeight = findViewById(R.id.btn_collapse_unit_weight)
        btnCollapseCombinedShear = findViewById(R.id.btn_collapse_combined_shear)
        btnCollapseRebarArea = findViewById(R.id.btn_collapse_rebar_area)
        btnCollapseAreaPerLength = findViewById(R.id.btn_collapse_area_per_length)
        btnCollapseWallSpacing = findViewById(R.id.btn_collapse_wall_spacing)
        
        contentLongitudinal = findViewById(R.id.content_longitudinal)
        contentShear = findViewById(R.id.content_shear)
        contentUnitWeight = findViewById(R.id.content_unit_weight)
        contentCombinedShear = findViewById(R.id.content_combined_shear)
        contentRebarArea = findViewById(R.id.content_rebar_area)
        contentAreaPerLength = findViewById(R.id.content_area_per_length)
        contentWallSpacing = findViewById(R.id.content_wall_spacing)
    }
    
    private fun setupTextWatchers() {
        // Subscribe to value change events for all inputs
        areaInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateLongitudinalResult() }
        })
        
        diameterInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateLongitudinalResult() }
        })
        
        areaSInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateShearResult() }
        })
        
        diameterSInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateShearResult() }
        })
        
        legInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateShearResult() }
        })
        
        diameter3Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateUnitWeightResult() }
        })
        
        spacing1Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateCombinedShearResult() }
        })
        
        spacing2Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateCombinedShearResult() }
        })
        
        dia1Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateCombinedShearResult() }
        })
        
        dia2Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateCombinedShearResult() }
        })
        
        dia3Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateCombinedShearResult() }
        })
        
        leg1Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateCombinedShearResult() }
        })
        
        leg2Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateCombinedShearResult() }
        })
        
        leg3Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateCombinedShearResult() }
        })
        
        cbDiaRebarAreaInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateRebarArea() }
        })
        
        tbQtyRebarAreaInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateRebarArea() }
        })
        
        tbArea5Input.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateAreaPerLength() }
        })
        
        tbLengthInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateAreaPerLength() }
        })
        
        cmbDiameterSpacingInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateWallSpacing() }
        })
        
        txtRebarSInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { updateWallSpacing() }
        })
        
        // Setup collapse/expand button
        setupCollapseButton()
        
        // Setup section collapse buttons
        setupSectionCollapseButtons()
    }
    
    private fun setupSectionCollapseButtons() {
        // Longitudinal section
        btnCollapseLongitudinal.setOnClickListener {
            toggleSection("longitudinal", contentLongitudinal, btnCollapseLongitudinal, isLongitudinalExpanded)
            isLongitudinalExpanded = !isLongitudinalExpanded
        }
        
        // Shear section
        btnCollapseShear.setOnClickListener {
            toggleSection("shear", contentShear, btnCollapseShear, isShearExpanded)
            isShearExpanded = !isShearExpanded
        }
        
        // Unit Weight section
        btnCollapseUnitWeight.setOnClickListener {
            toggleSection("unit_weight", contentUnitWeight, btnCollapseUnitWeight, isUnitWeightExpanded)
            isUnitWeightExpanded = !isUnitWeightExpanded
        }
        
        // Combined Shear section
        btnCollapseCombinedShear.setOnClickListener {
            toggleSection("combined_shear", contentCombinedShear, btnCollapseCombinedShear, isCombinedShearExpanded)
            isCombinedShearExpanded = !isCombinedShearExpanded
        }
        
        // Rebar Area section
        btnCollapseRebarArea.setOnClickListener {
            toggleSection("rebar_area", contentRebarArea, btnCollapseRebarArea, isRebarAreaExpanded)
            isRebarAreaExpanded = !isRebarAreaExpanded
        }
        
        // Area Per Length section
        btnCollapseAreaPerLength.setOnClickListener {
            toggleSection("area_per_length", contentAreaPerLength, btnCollapseAreaPerLength, isAreaPerLengthExpanded)
            isAreaPerLengthExpanded = !isAreaPerLengthExpanded
        }
        
        // Wall Spacing section
        btnCollapseWallSpacing.setOnClickListener {
            toggleSection("wall_spacing", contentWallSpacing, btnCollapseWallSpacing, isWallSpacingExpanded)
            isWallSpacingExpanded = !isWallSpacingExpanded
        }
    }
    
    private fun toggleSection(sectionName: String, contentView: LinearLayout, button: ImageButton, isExpanded: Boolean) {
        if (isExpanded) {
            // Collapse section
            contentView.animate()
                .alpha(0f)
                .setDuration(200)
                .withEndAction {
                    contentView.visibility = View.GONE
                }
                .start()
            button.setImageResource(R.drawable.ic_section_expand)
            Log.d("MainActivity", "$sectionName section collapsed")
        } else {
            // Expand section
            contentView.visibility = View.VISIBLE
            contentView.alpha = 0f
            contentView.animate()
                .alpha(1f)
                .setDuration(200)
                .start()
            button.setImageResource(R.drawable.ic_section_collapse)
            Log.d("MainActivity", "$sectionName section expanded")
        }
    }
    
    private fun setupCollapseButton() {
        collapseButton.setOnClickListener {
            if (isAppExpanded) {
                collapseApp()
            } else {
                expandApp()
            }
        }
    }
    
    private fun collapseApp() {
        isAppExpanded = false
        scrollableContent.animate()
            .alpha(0f)
            .setDuration(300)
                            .withEndAction {
                    scrollableContent.visibility = View.GONE
                }
            .start()
        collapseButton.setImageResource(R.drawable.ic_expand)
        Log.d("MainActivity", "App collapsed")
    }
    
    private fun expandApp() {
        isAppExpanded = true
        scrollableContent.visibility = View.VISIBLE
        scrollableContent.alpha = 0f
        scrollableContent.animate()
            .alpha(1f)
            .setDuration(300)
            .start()
        collapseButton.setImageResource(R.drawable.ic_collapse)
        Log.d("MainActivity", "App expanded")
    }
    
    private fun updateLongitudinalResult() {
        val areaText = areaInput.text.toString()
        val diameterText = diameterInput.text.toString()
        
        if (areaText.isNotEmpty() && diameterText.isNotEmpty()) {
            try {
                val area = areaText.toDouble()
                val diameter = diameterText.toDouble()
                val result = area / (0.25 * PI * diameter.pow(2))
                val roundedResult = ceil(result).toInt()
                val diameterInt = diameter.toInt()
                resultOutput.text = "${roundedResult}T${diameterInt}"
            } catch (e: NumberFormatException) {
                resultOutput.text = "Invalid input"
            }
        } else {
            resultOutput.text = ""
        }
    }
    
    private fun updateShearResult() {
        val areaText = areaSInput.text.toString()
        val diameterText = diameterSInput.text.toString()
        val legText = legInput.text.toString()
        
        if (areaText.isNotEmpty() && diameterText.isNotEmpty() && legText.isNotEmpty()) {
            try {
                val area = areaText.toDouble()
                val diameter = diameterText.toDouble()
                val leg = legText.toDouble()
                val result1 = (0.25 * PI * diameter.pow(2) * leg * 1000) / area
                val roundedResult = (floor(result1 / 10) * 10).toInt()
                result1Output.text = "${leg}L-T${diameter}/${roundedResult}"
            } catch (e: NumberFormatException) {
                result1Output.text = "Invalid input"
            }
        } else {
            result1Output.text = ""
        }
    }
    
    private fun updateUnitWeightResult() {
        val diameterText = diameter3Input.text.toString()
        
        if (diameterText.isNotEmpty()) {
            try {
                val diameter = diameterText.toDouble()
                val result3 = round((diameter.pow(2) / 162) * 1000) / 1000
                result3Output.text = "$result3 kg/m"
            } catch (e: NumberFormatException) {
                result3Output.text = "Invalid input"
            }
        } else {
            result3Output.text = ""
        }
    }
    
    private fun updateCombinedShearResult() {
        val spacing1Text = spacing1Input.text.toString()
        val spacing2Text = spacing2Input.text.toString()
        val dia1Text = dia1Input.text.toString()
        val dia2Text = dia2Input.text.toString()
        val dia3Text = dia3Input.text.toString()
        val leg1Text = leg1Input.text.toString()
        val leg2Text = leg2Input.text.toString()
        val leg3Text = leg3Input.text.toString()
        
        if (spacing1Text.isNotEmpty() && spacing2Text.isNotEmpty() && 
            dia1Text.isNotEmpty() && dia2Text.isNotEmpty() && dia3Text.isNotEmpty() &&
            leg1Text.isNotEmpty() && leg2Text.isNotEmpty() && leg3Text.isNotEmpty()) {
            try {
                val spacing1 = spacing1Text.toDouble()
                val spacing2 = spacing2Text.toDouble()
                val dia1 = dia1Text.toDouble()
                val dia2 = dia2Text.toDouble()
                val dia3 = dia3Text.toDouble()
                val leg1 = leg1Text.toDouble()
                val leg2 = leg2Text.toDouble()
                val leg3 = leg3Text.toDouble()
                
                val result1 = (0.25 * PI * dia1.pow(2) * leg1) / (spacing1 / 1000)
                val result2 = (0.25 * PI * dia2.pow(2) * leg2) / (spacing2 / 1000)
                val result3 = (0.25 * PI * dia3.pow(2) * leg3 * 1000) / (result1 + result2)
                val roundedResult = (floor(result3 / 10) * 10).toInt()
                result2Output.text = "${leg3}L-T${dia3}/${roundedResult}"
            } catch (e: NumberFormatException) {
                result2Output.text = "Invalid input"
            }
        } else {
            result2Output.text = ""
        }
    }
    
    private fun updateRebarArea() {
        val diaText = cbDiaRebarAreaInput.text.toString()
        val qtyText = tbQtyRebarAreaInput.text.toString()
        
        if (diaText.isNotEmpty() && qtyText.isNotEmpty()) {
            try {
                val dia = diaText.toDouble()
                val qty = qtyText.toDouble()
                val rebararea = (0.25 * PI * dia.pow(2) * qty)
                val roundedResult = round(rebararea * 100) / 100
                lblRebarAreaOutput.text = "$roundedResult mm²"
            } catch (e: NumberFormatException) {
                lblRebarAreaOutput.text = "Invalid input"
            }
        } else {
            lblRebarAreaOutput.text = ""
        }
    }
    
    private fun updateAreaPerLength() {
        val areaText = tbArea5Input.text.toString()
        val lengthText = tbLengthInput.text.toString()
        
        if (areaText.isNotEmpty() && lengthText.isNotEmpty()) {
            try {
                val area = areaText.toDouble()
                val length = lengthText.toDouble()
                val rebararea = (area / length)
                val roundedResult = round(rebararea * 100) / 100
                lblResultAreaOutput.text = "$roundedResult mm²/m"
            } catch (e: NumberFormatException) {
                lblResultAreaOutput.text = "Invalid input"
            }
        } else {
            lblResultAreaOutput.text = ""
        }
    }
    
    private fun updateWallSpacing() {
        val diaText = cmbDiameterSpacingInput.text.toString()
        val areaText = txtRebarSInput.text.toString()
        
        if (diaText.isNotEmpty() && areaText.isNotEmpty()) {
            try {
                val dia = diaText.toDouble()
                val area = areaText.toDouble()
                val spacing = (0.25 * PI * dia.pow(2)) / area
                lblSpacingWallOutput.text = "${floor(spacing).toInt()} mm"
            } catch (e: NumberFormatException) {
                lblSpacingWallOutput.text = "Invalid input"
            }
        } else {
            lblSpacingWallOutput.text = ""
        }
    }

    private fun setOriginalValues() {
        // Set original values from the desktop application screenshot
        
        // Longitudinal Reinforcement
        areaInput.setText("402.12")
        diameterInput.setText("16")
        
        // Shear Reinforcement
        areaSInput.setText("1047.05")
        diameterSInput.setText("10")
        legInput.setText("2")
        
        // Unit Weight
        diameter3Input.setText("10")
        
        // Combined Shear Reinforcement
        spacing1Input.setText("200")
        spacing2Input.setText("150")
        dia1Input.setText("12")
        dia2Input.setText("10")
        dia3Input.setText("12")
        leg1Input.setText("3")
        leg2Input.setText("1")
        leg3Input.setText("3")
        
        // Rebar Cross-Sectional Area
        cbDiaRebarAreaInput.setText("16")
        tbQtyRebarAreaInput.setText("2")
        
        // Area Per Length
        tbArea5Input.setText("1750")
        tbLengthInput.setText("2.5")
        
        // Wall Rebar Spacing (STAAD)
        cmbDiameterSpacingInput.setText("12")
        txtRebarSInput.setText("0.50")
        
        // Log the values being set
        Log.d("MainActivity", "Setting initial values from desktop app screenshot")
        
        // Trigger all calculations to show initial results
        updateLongitudinalResult()
        updateShearResult()
        updateUnitWeightResult()
        updateCombinedShearResult()
        updateRebarArea()
        updateAreaPerLength()
        updateWallSpacing()
    }
}
