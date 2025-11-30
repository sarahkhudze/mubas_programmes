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
package com.example.courses.data

import com.example.courses.R
import com.example.courses.model.Topic

object DataSource {
    // Schools (used as clickable cards)
    val schools = listOf(
        Topic(R.string.school_engineering, 13, R.drawable.engineering),
        Topic(R.string.school_science_tech, 14, R.drawable.science_tech),
        Topic(R.string.school_business, 11, R.drawable.business),
        Topic(R.string.school_education_comm, 9, R.drawable.education),
        Topic(R.string.school_built, 6, R.drawable.architecture)
    )

    // Map each school (by string resource ID) to its list of programmes
    val schoolToProgrammesMap = mapOf(
        R.string.school_engineering to listOf(
            Topic(R.string.p_automobile_eng, 4, R.drawable.engineering),
            Topic(R.string.p_biomedical_eng, 4, R.drawable.engineering),
            Topic(R.string.p_civil_eng, 4, R.drawable.engineering),
            Topic(R.string.p_electrical_electronics_eng, 4, R.drawable.engineering),
            Topic(R.string.p_ece_eng, 4, R.drawable.engineering),
            Topic(R.string.p_elect_telecom_eng, 4, R.drawable.engineering),
            Topic(R.string.p_energy_eng, 4, R.drawable.engineering),
            Topic(R.string.p_geological_eng, 4, R.drawable.engineering),
            Topic(R.string.p_industrial_eng, 4, R.drawable.engineering),
            Topic(R.string.p_mechanical_eng, 4, R.drawable.engineering),
            Topic(R.string.p_metallurgy_minerals, 4, R.drawable.engineering),
            Topic(R.string.p_mining_eng, 4, R.drawable.engineering),
            Topic(R.string.p_petroleum_eng, 4, R.drawable.engineering)
        ),
        R.string.school_science_tech to listOf(
            Topic(R.string.p_cybersecurity, 4, R.drawable.science_tech),
            Topic(R.string.p_environmental_health, 4, R.drawable.science_tech),
            Topic(R.string.p_env_mgmt_tech, 4, R.drawable.science_tech),
            Topic(R.string.p_food_science, 4, R.drawable.science_tech),
            Topic(R.string.p_industrial_physics, 4, R.drawable.science_tech),
            Topic(R.string.p_ind_lab_tech, 4, R.drawable.science_tech),
            Topic(R.string.p_it, 4, R.drawable.science_tech),
            Topic(R.string.p_mis, 4, R.drawable.science_tech),
            Topic(R.string.p_math_ed_math_comp, 4, R.drawable.science_tech),
            Topic(R.string.p_math_ed_math_stats, 4, R.drawable.science_tech),
            Topic(R.string.p_math_ed_stats_comp, 4, R.drawable.science_tech),
            Topic(R.string.p_os_h, 4, R.drawable.science_tech),
            Topic(R.string.p_software_eng, 4, R.drawable.science_tech),
            Topic(R.string.p_data_science, 4, R.drawable.science_tech)
        ),
        R.string.school_business to listOf(
            Topic(R.string.p_accountancy, 4, R.drawable.business),
            Topic(R.string.p_bba_generic, 4, R.drawable.business),
            Topic(R.string.p_bba_marketing, 4, R.drawable.business),
            Topic(R.string.p_commerce_banking_finance, 4, R.drawable.business),
            Topic(R.string.p_commerce_entrepreneurship, 4, R.drawable.business),
            Topic(R.string.p_commerce_taxation, 4, R.drawable.business),
            Topic(R.string.p_commerce_tourism, 4, R.drawable.business),
            Topic(R.string.p_commerce_internal_audit, 4, R.drawable.business),
            Topic(R.string.p_insurance_risk_mgmt, 4, R.drawable.business),
            Topic(R.string.p_procurement_logistics, 4, R.drawable.business),
            Topic(R.string.p_llb, 4, R.drawable.law) // note: you may add law icon if needed
        ),
        R.string.school_education_comm to listOf(
            Topic(R.string.p_ba_business_comm, 4, R.drawable.education),
            Topic(R.string.p_ba_digital_journalism, 4, R.drawable.education),
            Topic(R.string.p_ba_journalism, 4, R.drawable.education),
            Topic(R.string.p_ba_public_relations, 4, R.drawable.education),
            Topic(R.string.p_ba_social_behavior_change_comm, 4, R.drawable.education),
            Topic(R.string.p_bed_business_comp, 4, R.drawable.education),
            Topic(R.string.p_btech_edu_science, 4, R.drawable.education),
            Topic(R.string.p_btech_edu_tech, 4, R.drawable.education),
            Topic(R.string.p_mvte, 4, R.drawable.education)
        ),
        R.string.school_built to listOf(
            Topic(R.string.p_bsc_arch_studies, 4, R.drawable.architecture),
            Topic(R.string.p_bsc_land_economy, 4, R.drawable.architecture),
            Topic(R.string.p_bsc_land_survey, 4, R.drawable.architecture),
            Topic(R.string.p_bsc_quantity_survey, 4, R.drawable.architecture),
            Topic(R.string.p_bsc_real_estate, 4, R.drawable.architecture),
            Topic(R.string.p_bsc_urban_regional, 4, R.drawable.architecture)
        )
    )
}