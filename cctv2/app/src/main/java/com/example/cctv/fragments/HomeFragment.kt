package com.example.cctv.fragments

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.cctv.ProductM
import com.example.cctv.R
import com.example.cctv.adapters.ProductAdapter
import com.example.cctv.model.CartI
import com.example.cctvapp.adapters.ImageSliderAdapter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class HomeFragment : Fragment() {

    private lateinit var homeImgSlider: ViewPager2
    private lateinit var homeProductRecycle: RecyclerView
    private lateinit var sharedPref: SharedPreferences
    private lateinit var productList: ArrayList<ProductM>


    private val sliderHandler = Handler(Looper.getMainLooper())

    private val imageList = listOf(
        R.drawable.ca,
        R.drawable.cb,
        R.drawable.cc,
        R.drawable.cd
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        sharedPref = requireContext().getSharedPreferences("CCTV_APP", Context.MODE_PRIVATE)

        homeImgSlider = view.findViewById(R.id.homeImgSlider)
        homeProductRecycle = view.findViewById(R.id.recycleHomeProduct)


        homeImgSlider.adapter = ImageSliderAdapter(imageList)

        homeImgSlider.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                sliderHandler.removeCallbacks(slideRunnable)
                sliderHandler.postDelayed(slideRunnable, 3000)
            }
        })

        // Setup Grid Layout (2 per row)
        homeProductRecycle.layoutManager = GridLayoutManager(requireContext(), 2)

        productList = arrayListOf(
            ProductM("HikVision Turbo HD", "Rs.2,999", R.drawable.hik),
            ProductM("CP Plus Dome", "Rs.3,499", R.drawable.cpplus),
            ProductM("Dahua Bullet Outdoor", "Rs.4,199", R.drawable.dhaua),
            ProductM("MI Wireless Cam", "Rs.2,299", R.drawable.mi),
            ProductM("TP-Link Cloud Camera","Rs.4,000",R.drawable.cloudcctv),
            ProductM("Wifi 1080P HD IP Dome CCTV","Rs.2,500",R.drawable.nightdome),
            ProductM("Hikvision 16 Inch HD DVR,16ch","Rs.12,500",R.drawable.dvrhik),
            ProductM("MokerLink 8 Port PoE Switch","Rs.11,274",R.drawable.poe),
            ProductM("AvesView CAT6 Cabel 1000ft","Rs.21,000",R.drawable.catcable),
            ProductM("D-Link RJ45 Connector (100pcs)","Rs.300",R.drawable.rj),
            ProductM("WD Purple 1TB Hard Disk","Rs.3,950",R.drawable.harddiskone),
            ProductM("Western Digital Hardware 2TB Hard Disk","Rs.5,563",R.drawable.hdisktwo),
            ProductM("RG7 2U CCTV DVR Rack","Rs.1975",R.drawable.dvrrack),
            ProductM("Electotech combo BNC/DC Pins","Rs.284",R.drawable.bnc)
        )
        homeProductRecycle.adapter = ProductAdapter(requireContext(),productList, :: addToCart)

        return view
    }

    private val slideRunnable = Runnable {
        if (homeImgSlider.adapter != null) {
            val nextItem = (homeImgSlider.currentItem + 1) % imageList.size
            homeImgSlider.currentItem = nextItem
        }
    }

    private fun addToCart(product: ProductM) {
        val gson = Gson()
        val existing = sharedPref.getString("CCTV_APP", null)
        val type = object : TypeToken<MutableList<CartI>>() {}.type
        val list: MutableList<CartI> = if (existing != null) gson.fromJson(existing, type) else mutableListOf()

       // list.add(product)

        // Convert ProductM to CartI
        val cartItem = CartI(
            title = product.name,
            price = product.price,
            type = "Item"
        )

        list.add(cartItem)

        sharedPref.edit().putString("cart_items", gson.toJson(list)).apply()
        Toast.makeText(requireContext(), "Product added to cart", Toast.LENGTH_SHORT).show()
//        val sharedPref = requireContext().getSharedPreferences("CCTV_APP", Context.MODE_PRIVATE)
//        val gson = Gson()
//        val existing = sharedPref.getString("CCTV_APP", null)
//        val type = object : TypeToken<MutableList<CartI>>() {}.type
//        val list: MutableList<CartI> = if (existing != null) gson.fromJson(existing, type) else mutableListOf()
//

    }

    override fun onPause() {
        super.onPause()
        sliderHandler.removeCallbacks(slideRunnable)
    }

    override fun onResume() {
        super.onResume()
        sliderHandler.postDelayed(slideRunnable, 3000)
    }
}