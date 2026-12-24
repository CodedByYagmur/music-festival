package com.lessontutorial.musicfestival

import com.lessontutorial.musicfestival.FestivalItem.Artist
import com.lessontutorial.musicfestival.FestivalItem.DayHeader
import com.lessontutorial.musicfestival.FestivalItem.Headliner

class FestivalRepository {

    fun getItems(): ArrayList<FestivalItem> = arrayListOf(
        // Day 1
        DayHeader("Day 1", "Friday, July 16"),
        Headliner("The Paper Comets", "Indie Rock", "Main Stage", "22:00", R.drawable.paper_comets),
        Artist("Luna Harbor", "Dream Pop", "Lake Stage", "18:00", R.drawable.luna_harbor),
        Artist("Copper Foxes", "Folk", "Forest Stage", "19:30", R.drawable.copper_foxes),

        // Day 2
        DayHeader("Day 2", "Saturday, July 17"),
        Headliner("Neon Atlas", "Electronic", "Main Stage", "23:00", R.drawable.neon_atlas),
        Artist("Velvet Static", "Alternative", "Lake Stage", "17:00", R.drawable.velvet_static),
        Artist("Mira Sol", "Jazz", "Forest Stage", "20:00", R.drawable.mira_sol),

        // Day 3
        DayHeader("Day 3", "Sunday, July 18"),
        Headliner("Golden Meridian", "Pop Rock", "Main Stage", "21:30", R.drawable.golden_meridian),
        Artist("Paper Lanterns", "Acoustic", "Forest Stage", "16:00", R.drawable.paper_lanterns),
        Artist("Echo District", "Hip Hop", "Lake Stage", "17:30", R.drawable.echo_district),
        Artist("Northern Tide", "Blues", "Forest Stage", "18:45", R.drawable.northern_tide),
        Artist("Pixel Garden", "Synth Pop", "Lake Stage", "19:45", R.drawable.pixel_garden)
    )
}
