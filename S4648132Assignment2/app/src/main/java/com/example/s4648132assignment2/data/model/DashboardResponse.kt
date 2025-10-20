// --- THIS IS THE CRITICAL FIX ---
// The package name must match the folder structure exactly.
package com.example.s4648132assignment2.data.model

import com.example.s4648132assignment2.data.Entity

// This class models the entire JSON response from the dashboard endpoint.
data class DashboardResponse(
    val entities: List<Entity>,
    val entityTotal: Int
)
