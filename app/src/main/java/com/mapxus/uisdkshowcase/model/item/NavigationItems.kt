package com.mapxus.uisdkshowcase.model.item

import com.mapxus.uisdkshowcase.R

object NavigationModes : Item {
    override val title: String = "Navigation Modes"
    override val description: String = "Configure supported navigation modes"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object PublicTransportModes : Item {
    override val title: String = "Public Transport Modes"
    override val description: String = "Configure supported public transport modes"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object MaximumRoutePlanningDistance : Item {
    override val title: String = "Max Route Planning Distance"
    override val description: String = "Configure maximum allowed distance for route planning"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object NavigationRoadSnapStrength : Item {
    override val title: String = "Navigation Road Snap Strength"
    override val description: String = "Configure how strongly the navigation snaps to roads"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object NoRouteAvailableTitle : Item {
    override val title: String = "No Route Available Title"
    override val description: String = "Configure title when no route is available"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object NoRouteAvailableMessage : Item {
    override val title: String = "No Route Available Message"
    override val description: String = "Configure message when no route is available"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object EnableBearingCalibration : Item {
    override val title: String = "Enable Bearing Calibration"
    override val description: String = "Toggle compass bearing calibration support during navigation"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object RouteRenderMode : Item {
    override val title: String = "Route Render Mode"
    override val description: String = "Configure how navigation routes are rendered"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object EnableReroute : Item {
    override val title: String = "Enable Reroute"
    override val description: String = "Toggle automatic rerouting during navigation"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object EnableVRNavigation : Item {
    override val title: String = "Enable VR Navigation"
    override val description: String = "Toggle visual navigation during navigation"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}

object EnableBuildingLineValid : Item {
    override val title: String = "Enable Building Line Valid"
    override val description: String = "Toggle building line validation"
    override val photoResInt: Int = R.drawable.ic_launcher_background
}
