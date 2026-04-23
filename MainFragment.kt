package com.example.mdk_03_block_2

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import com.google.android.material.snackbar.Snackbar


class MainFragment : Fragment() {

    private lateinit var formulaImg: ImageView
    private lateinit var countBtn: Button
    private lateinit var dataEdit: EditText
    private lateinit var shapesSpinner: Spinner


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_main, container, false)

        formulaImg = view.findViewById(R.id.formula)
        countBtn = view.findViewById(R.id.count_btn)
        dataEdit = view.findViewById(R.id.data)
        shapesSpinner = view.findViewById(R.id.shapes)

        val shapesArray = arrayOf("Выберите фигуру","Круг", "Треугольник")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, shapesArray)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        shapesSpinner.adapter = adapter

        shapesSpinner.onItemSelectedListener = object:AdapterView.OnItemSelectedListener{
            override fun onNothingSelected(p0: AdapterView<*>?) { }

            override fun onItemSelected(p0: AdapterView<*>?, p1: View?, pos: Int, p3: Long) {
                when(pos){
                    1 -> formulaImg.setImageResource(R.drawable.circle)
                    2 -> formulaImg.setImageResource(R.drawable.triangle)
                    else -> formulaImg.setImageResource(0)
                }
            }
        }

        countBtn.setOnClickListener{
            var input = dataEdit.text.toString().trim()
            var shape = shapesSpinner.selectedItemPosition

            when(shape){
                1 -> {
                    val p = input.toDoubleOrNull()
                    if (p == null || p<=0.0)
                        showSnackbar(view, "Некорректные данные")
                    else
                    {
                        val radius = p/(2 * Math.PI)
                        val newFragment = ResultFragment(radius, "Круг")
                        parentFragmentManager.beginTransaction()
                            .replace(R.id.fragment_container, newFragment)
                            .commit()
                    }
                }
                2 -> {
                    val parts = input.split(" ")
                    if (parts.size < 2)
                        showSnackbar(view, "Введите а и b через пробел")
                    else{
                        val a = parts[0].toDoubleOrNull()
                        val b = parts[1].toDoubleOrNull()

                        if (a == null || a <= 0 || b == null || b <= 0)
                            showSnackbar(view, "a и b должны быть больше нуля и введены через точку (если они вещественные)")
                        else{
                            val p = 2*a + b
                            val newFragment = ResultFragment(p, "Треугольник")
                            parentFragmentManager.beginTransaction()
                                .replace(R.id.fragment_container, newFragment)
                                .commit()
                        }
                    }
                }
            }
        }

        return view
    }

    private fun showSnackbar(view: View, message: String){
        val snackbar = Snackbar.make(view, message, Snackbar.LENGTH_LONG)
        snackbar.setAction("Ок"){
            snackbar.dismiss()
        }
        snackbar.show()
    }
}