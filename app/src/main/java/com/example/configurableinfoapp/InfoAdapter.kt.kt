package com.example.configurableinfoapp

import android.content.Context
import android.graphics.Color
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class InfoAdapter(
    private val ctx: Context,
    private val components: List<ComponentConfig>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_CARD = 1
        private const val TYPE_GRID = 2
    }

    private val config = ConfigManager.getConfig()

    override fun getItemViewType(position: Int): Int {
        val c = components[position]
        return if (c.type == "grid") TYPE_GRID else TYPE_CARD
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val view = inflater.inflate(R.layout.item_card, parent, false)
        return if (viewType == TYPE_GRID) {
            GridHolder(view)
        } else {
            CardHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val c = components[position]
        if (holder is CardHolder) holder.bind(c)
        if (holder is GridHolder) holder.bind(c)
    }

    override fun getItemCount(): Int = components.size

    // -------- Normal card (About, Contact) --------
    inner class CardHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.title)
        private val desc: TextView = itemView.findViewById(R.id.description)
        private val card: CardView = itemView as CardView

        fun bind(c: ComponentConfig) {
            title.text = c.title ?: ""
            desc.text = c.description ?: ""

            // Styles from JSON
            card.setCardBackgroundColor(Color.parseColor(config.defaultStyles.cardBackground))
            card.radius = config.defaultStyles.cardCornerRadius.toFloat()

            title.setTextSize(
                TypedValue.COMPLEX_UNIT_SP,
                config.defaultStyles.titleTextSizeSp.toFloat()
            )
            desc.setTextSize(
                TypedValue.COMPLEX_UNIT_SP,
                config.defaultStyles.bodyTextSizeSp.toFloat()
            )

            // Ensure visible text color
            title.setTextColor(Color.BLACK)
            desc.setTextColor(Color.BLACK)

            // Card margin
            val params = card.layoutParams as ViewGroup.MarginLayoutParams
            val marginPx = dpToPx(ctx, config.spacing.cardMarginDp)
            params.setMargins(marginPx, marginPx, marginPx, marginPx)
            card.layoutParams = params

            // Card inner padding
            val pad = dpToPx(ctx, config.spacing.cardPaddingDp)
            card.setContentPadding(pad, pad, pad, pad)

            // Optional fixed height if provided
            c.heightDp?.let { h ->
                val lp = card.layoutParams
                lp.height = dpToPx(ctx, h)
                card.layoutParams = lp
            }
        }
    }

    // -------- Grid card (Products) --------
    inner class GridHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val card: CardView = itemView as CardView
        private val title: TextView = itemView.findViewById(R.id.title)
        private val desc: TextView = itemView.findViewById(R.id.description)
        private val container: FrameLayout = itemView.findViewById(R.id.content_container)

        fun bind(c: ComponentConfig) {
            // Show section title
            title.text = c.title ?: "Grid"
            title.setTextSize(
                TypedValue.COMPLEX_UNIT_SP,
                config.defaultStyles.titleTextSizeSp.toFloat()
            )
            title.setTextColor(Color.BLACK)

            // Optional small helper text under title
            desc.text = ""
            desc.visibility = View.GONE

            // Clear previous grid
            container.removeAllViews()

            // Create nested RecyclerView for tiles
            val rv = RecyclerView(ctx)
            rv.layoutManager = GridLayoutManager(ctx, 3)

            val tiles = c.tiles ?: listOf("A", "B", "C", "D", "E", "F")
            rv.adapter = object : RecyclerView.Adapter<TileVH>() {
                override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TileVH {
                    val tv = LayoutInflater.from(parent.context)
                        .inflate(R.layout.item_grid_tile, parent, false)
                    return TileVH(tv)
                }

                override fun onBindViewHolder(holder: TileVH, position: Int) {
                    holder.bind(tiles[position])
                }

                override fun getItemCount(): Int = tiles.size
            }

            val pad = dpToPx(ctx, config.spacing.gridSpacingDp)
            rv.setPadding(pad, 0, pad, pad)

            container.addView(
                rv,
                FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            )

            card.setCardBackgroundColor(Color.parseColor(config.defaultStyles.cardBackground))

            // Allow grid card to wrap its content unless heightDp is set
            c.heightDp?.let { h ->
                val lp = card.layoutParams
                lp.height = dpToPx(ctx, h)
                card.layoutParams = lp
            }
        }
    }

    // -------- Tile ViewHolder --------
    inner class TileVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tileText: TextView = itemView.findViewById(R.id.tile_text)

        fun bind(text: String) {
            tileText.text = text
            tileText.setTextSize(
                TypedValue.COMPLEX_UNIT_SP,
                config.defaultStyles.bodyTextSizeSp.toFloat()
            )
            tileText.setTextColor(Color.BLACK)
        }
    }

    private fun dpToPx(context: Context, dp: Int): Int {
        return (dp * context.resources.displayMetrics.density).toInt()
    }
}
