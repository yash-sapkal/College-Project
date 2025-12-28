package com.example.cctv.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cctv.adapter.InstallationAdapter
import com.example.cctv.InstallationM
import com.example.cctv.R

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [InstallationFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class InstallationFragment : Fragment() {

    private lateinit var recycleInstallation: RecyclerView
    private lateinit var serviceList: ArrayList<InstallationM>
    private lateinit var adapter: InstallationAdapter

    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_installation, container, false)

        recycleInstallation = view.findViewById(R.id.recycleInstallation)
        recycleInstallation.layoutManager = LinearLayoutManager(requireContext())

        serviceList = arrayListOf(
            InstallationM("Basic Camera Setup","Two Camera setup with DVR, Power Supply, 1TB HardDisk,Free Wireless Mouse","Rs.9,999",R.drawable.basic),
            InstallationM("Full Home Setup","Hikvision 2MP Mic 4 Channel Full HD DVR Kit with 4 CCTV Cameras","Rs.17,450",R.drawable.foursetup),
            InstallationM("Office Installation","HIKVISION 2MP IP NIGHT VISION NETWORK CCTV CAMERA NVR KIT – 6 CAMERAS PACKAGE","Rs.26,990",R.drawable.sixsetup),
            InstallationM("Factory Installation","Dhaua 2MP IP NETWORK CCTV CAMERA NVR KIT - 15 CAMERAS PACKAG","Rs.49,990",R.drawable.factorysetup)

        )
        adapter = InstallationAdapter(requireContext(), serviceList)
        recycleInstallation.adapter = adapter
        return view
        // Inflate the layout for this fragment

    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment InstallationFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            InstallationFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}