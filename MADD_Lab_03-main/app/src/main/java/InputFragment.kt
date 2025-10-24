package com.example.madd_lab_02

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.madd_lab_02.databinding.FragmentInputBinding
import android.widget.Toast

class InputFragment : Fragment() {

    private var _binding: FragmentInputBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInputBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCalculate.setOnClickListener {
            val a = binding.etFirst.text.toString().trim().toDoubleOrNull()
            val b = binding.etSecond.text.toString().trim().toDoubleOrNull()

            if (a == null || b == null) {
                Toast.makeText(requireContext(), "Enter valid numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val op = when (binding.rgOps.checkedRadioButtonId) {
                R.id.rbAdd -> '+'
                R.id.rbSub -> '-'
                R.id.rbMul -> '×'
                R.id.rbDiv -> '÷'
                else -> {
                    Toast.makeText(requireContext(), "Select an operation", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            if (op == '÷' && b == 0.0) {
                Toast.makeText(requireContext(), "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = when (op) {
                '+' -> a + b
                '-' -> a - b
                '×' -> a * b
                '÷' -> a / b
                else -> 0.0
            }

            // Navigate to ResultFragment with arguments
            val args = Bundle().apply {
                putDouble("a", a)
                putDouble("b", b)
                putChar("op", op)
                putDouble("result", result)
            }

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ResultFragment().apply { arguments = args })
                .addToBackStack("result")
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
