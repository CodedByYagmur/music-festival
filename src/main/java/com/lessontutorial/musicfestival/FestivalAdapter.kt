package com.lessontutorial.musicfestival

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FestivalAdapter(
    private val items: List<FestivalItem>,
    private val onLike: (String, String) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_DAY = 0
        private const val TYPE_HEADLINER = 1
        private const val TYPE_ARTIST = 2
    }

    class DayViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val title: TextView =
            view.findViewById(R.id.dayTitle)

        val date: TextView =
            view.findViewById(R.id.dayDate)
    }

    class HeadlinerViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val image: ImageView =
            view.findViewById(R.id.artistImage)

        val name: TextView =
            view.findViewById(R.id.artistName)

        val details: TextView =
            view.findViewById(R.id.artistDetails)

        val like: Button =
            view.findViewById(R.id.likeButton)
    }

    class ArtistViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val image: ImageView =
            view.findViewById(R.id.artistImage)

        val name: TextView =
            view.findViewById(R.id.artistName)

        val genre: TextView =
            view.findViewById(R.id.artistGenre)

        val stageTime: TextView =
            view.findViewById(R.id.artistDetails)

        val like: Button =
            view.findViewById(R.id.likeButton)
    }

    override fun getItemCount(): Int = items.size

    override fun getItemViewType(position: Int): Int {

        return when (items[position]) {
            is FestivalItem.DayHeader -> TYPE_DAY
            is FestivalItem.Headliner -> TYPE_HEADLINER
            is FestivalItem.Artist -> TYPE_ARTIST
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {

        val inflater =
            LayoutInflater.from(parent.context)

        return when (viewType) {

            TYPE_DAY -> DayViewHolder(
                inflater.inflate(
                    R.layout.item_day_header,
                    parent, false
                )
            )

            TYPE_HEADLINER -> HeadlinerViewHolder(
                inflater.inflate(
                    R.layout.item_headliner,
                    parent, false
                )
            )

            TYPE_ARTIST -> ArtistViewHolder(
                inflater.inflate(
                    R.layout.item_artist,
                    parent, false
                )
            )

            else -> error("Unknown view type: $viewType")
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {

        val context = holder.itemView.context

        when (val item = items[position]) {

            is FestivalItem.DayHeader -> {

                val h = holder as DayViewHolder

                h.title.text = item.title
                h.date.text = item.date
            }

            is FestivalItem.Headliner -> {

                val h = holder as HeadlinerViewHolder

                h.image.setImageResource(item.imageRes)
                h.name.text = item.name

                h.details.text = context.getString(
                    R.string.headliner_details,
                    item.genre,
                    item.stage,
                    item.time
                )

                h.like.setText(
                    if (item.isLiked)
                        R.string.liked
                    else
                        R.string.like
                )

                h.like.setOnClickListener {

                    item.isLiked = true

                    h.like.setText(R.string.liked)

                    onLike(item.name, item.stage)
                }
            }

            is FestivalItem.Artist -> {

                val h = holder as ArtistViewHolder

                h.image.setImageResource(item.imageRes)
                h.name.text = item.name
                h.genre.text = item.genre

                h.stageTime.text = context.getString(
                    R.string.stage_time,
                    item.stage,
                    item.time
                )

                h.like.setText(
                    if (item.isLiked)
                        R.string.liked
                    else
                        R.string.like
                )

                h.like.setOnClickListener {

                    item.isLiked = true

                    h.like.setText(R.string.liked)

                    onLike(item.name, item.stage)
                }
            }
        }
    }
}