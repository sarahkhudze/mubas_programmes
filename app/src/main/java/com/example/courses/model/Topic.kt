/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.courses.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.courses.R


data class Topic(
    @StringRes val name: Int,
    val availableCourses: Int,
    @DrawableRes val imageRes: Int
)

data class School(
    val nameRes: Int,
    val imageRes: Int,
    val programmeResList: List<Int>
)

val schools = listOf(
    School(
        nameRes = R.string.school_engineering,
        imageRes = R.drawable.engineering,
        programmeResList = listOf(
            R.string.p_automobile_eng,
            R.string.p_biomedical_eng,
            R.string.p_civil_eng,
            R.string.p_electrical_electronics_eng,
            R.string.p_ece_eng,
            R.string.p_elect_telecom_eng,
            R.string.p_energy_eng,
            R.string.p_geological_eng,
            R.string.p_industrial_eng,
            R.string.p_mechanical_eng,
            R.string.p_metallurgy_minerals,
            R.string.p_mining_eng,
            R.string.p_petroleum_eng
        )
    ),
    School(
        nameRes = R.string.school_science_tech,
        imageRes = R.drawable.science_tech,
        programmeResList = listOf(
            R.string.p_cybersecurity,
            R.string.p_environmental_health,
            R.string.p_env_mgmt_tech,
            R.string.p_food_science,
            R.string.p_industrial_physics,
            R.string.p_ind_lab_tech,
            R.string.p_it,
            R.string.p_mis,
            R.string.p_math_ed_math_comp,
            R.string.p_math_ed_math_stats,
            R.string.p_math_ed_stats_comp,
            R.string.p_os_h,
            R.string.p_software_eng,
            R.string.p_data_science
        )
    ),
    School(
        nameRes = R.string.school_business,
        imageRes = R.drawable.business,
        programmeResList = listOf(
            R.string.p_accountancy,
            R.string.p_bba_generic,
            R.string.p_bba_marketing,
            R.string.p_commerce_banking_finance,
            R.string.p_commerce_entrepreneurship,
            R.string.p_commerce_taxation,
            R.string.p_commerce_tourism,
            R.string.p_commerce_internal_audit,
            R.string.p_insurance_risk_mgmt,
            R.string.p_procurement_logistics,
            R.string.p_llb
        )
    ),
    School(
        nameRes = R.string.school_education_comm,
        imageRes = R.drawable.education,
        programmeResList = listOf(
            R.string.p_ba_business_comm,
            R.string.p_ba_digital_journalism,
            R.string.p_ba_journalism,
            R.string.p_ba_public_relations,
            R.string.p_ba_social_behavior_change_comm,
            R.string.p_bed_business_comp,
            R.string.p_btech_edu_science,
            R.string.p_btech_edu_tech,
            R.string.p_mvte
        )
    ),
    School(
        nameRes = R.string.school_built,
        imageRes = R.drawable.architecture,
        programmeResList = listOf(
            R.string.p_bsc_arch_studies,
            R.string.p_bsc_land_economy,
            R.string.p_bsc_land_survey,
            R.string.p_bsc_quantity_survey,
            R.string.p_bsc_real_estate,
            R.string.p_bsc_urban_regional
        )
    )
)

