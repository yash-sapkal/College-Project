package com.example.cctv.adapter
import android.content.Context
import android.content.SharedPreferences
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.cctv.InstallationM
import com.google.gson.Gson
import com.example.cctv.R
import com.example.cctv.model.CartI
import com.google.gson.reflect.TypeToken

class InstallationAdapter (
    private val context: Context,
    private val serviceList: List<InstallationM>
) : RecyclerView.Adapter<InstallationAdapter.ServiceViewHolder>(){

    private val sharedPref: SharedPreferences = context.getSharedPreferences("CCTV_APP", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val CART_PREF_KEY = "cart_items"

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ServiceViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_installation, parent, false)
        return ServiceViewHolder(view)
    }

    override fun onBindViewHolder(holder: InstallationAdapter.ServiceViewHolder, position: Int) {

        val item = serviceList[position]
        holder.image.setImageResource(item.image)
        holder.name.text = item.name
        holder.desc.text = item.desc
        holder.price.text = item.price

        holder.bookButton.setOnClickListener {
            val cartItems = CartI(
                title = item.name,
                price = item.price,
                type = "Service"
            )

            addToCart(cartItems)
            Toast.makeText(context,"Service Booked", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int = serviceList.size
        private fun addToCart(newItem: CartI) {
         val existing = sharedPref.getString(CART_PREF_KEY, null)
         val type = object : TypeToken<MutableList<CartI>>() {}.type
         val cartList: MutableList<CartI> = if (existing != null) {
             gson.fromJson(existing, type) }
             else {
             mutableListOf()
         }
            cartList.add(newItem)
            val updatedJson = gson.toJson(cartList)
            sharedPref.edit().putString(CART_PREF_KEY,updatedJson).apply()
         }
    inner class ServiceViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView){
        val image: ImageView = itemView.findViewById(R.id.imgService)
        val name: TextView = itemView.findViewById(R.id.tvServiceName)
        val desc: TextView = itemView.findViewById(R.id.tvServiceDesc)
        val price: TextView = itemView.findViewById(R.id.tvServicePrice)
        val bookButton: Button = itemView.findViewById(R.id.btnBookService)}
}



