package com.example.cctv
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cctv.R
import com.example.cctv.model.CartI

class CartAdapter (private val context: Context,
    private val itemList: List<CartI>) :
        RecyclerView.Adapter<CartAdapter.CartViewHolder>(){

    class CartViewHolder(itemView: View) :
            RecyclerView.ViewHolder(itemView){
                val tvTitle: TextView = itemView.findViewById(R.id.tvItemTitle)
                val tvPrice: TextView = itemView.findViewById(R.id.tvItemPrice)
                val tvType: TextView = itemView.findViewById(R.id.tvItemType)
            }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.cart_item,parent,false)
        return CartViewHolder(view)
    }



    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = itemList[position]
        holder.tvTitle.text = item.title
        holder.tvPrice.text = "Rs ${item.price}"

        val sharedPref = context.getSharedPreferences("user_pref", Context.MODE_PRIVATE)
        val username = sharedPref.getString("username", "User")

        if (item.type == "Service"){
            holder.tvType.text = "Mr/Ms. $username Confirm your Booking\n Engineer Name: Meet Sapkal \n Contact No: 9876543210"
        }else{
            holder.tvType.text = item.type
        }
    }
    override fun getItemCount(): Int = itemList.size
        }