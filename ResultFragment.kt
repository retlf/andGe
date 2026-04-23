package com.example.mdk_03_block_2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView

class ResultFragment(val result:Double,val shape:String) : Fragment() {

    private lateinit var regBtn: Button
    private lateinit var resText: TextView
    private lateinit var shapeText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_result, container, false)

        regBtn = view.findViewById(R.id.reg_btn)
        resText = view.findViewById(R.id.res)
        shapeText = view.findViewById(R.id.name)

        resText.text = String.format("%.2f", result)
        shapeText.text = shape

        regBtn.setOnClickListener{
            val newFragment = RegistrationFragment()
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, newFragment)
                .commit()
        }

        return view
    }

}