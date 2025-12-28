package com.example.cctv.adapters


import android.content.SharedPreferences
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.cctv.ProductM
import com.example.cctv.R
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Collections.list

 class ProductAdapter (
     private val context: Context,
    private val productList: ArrayList<ProductM>,
    private val onAddToCart: (ProductM) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(view: View) :
            RecyclerView.ViewHolder(view){
                val img: ImageView = view.findViewById(R.id.productImage)
        val name: TextView = view.findViewById(R.id.productName)
        val price: TextView = view.findViewById(R.id.productPrice)
        val btn: Button = view.findViewById(R.id.btnAddtoCart)
            }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product_card, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val item = productList[position]
        holder.img.setImageResource(item.image)
        holder.name.text = item.name
        holder.price.text = item.price
        holder.btn.setOnClickListener {
            onAddToCart(item)
        }

    }

     override fun getItemCount(): Int = productList.size
     }
