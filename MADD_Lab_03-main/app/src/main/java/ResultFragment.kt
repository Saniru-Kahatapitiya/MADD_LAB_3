package com.example.madd_lab_02

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.madd_lab_02.databinding.FragmentResultBinding

class ResultFragment : Fragment() {

    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val a = requireArguments().getDouble("a")
        val b = requireArguments().getDouble("b")
        val op = requireArguments().getChar("op")
        val result = requireArguments().getDouble("result")

        binding.tvExpression.text = formatExpression(a, b, op)
        binding.tvResult.text = formatNumber(result)

        binding.btnAgain.setOnClickListener {
            parentFragmentManager.popBackStack() // go back to input screen
        }
    }

    private fun formatNumber(n: Double): String {
        // Trim trailing .0 for integers
        val asLong = n.toLong()
        return if (n == asLong.toDouble()) asLong.toString() else n.toString()
    }

    private fun formatExpression(a: Double, b: Double, op: Char): String {
        return "${formatNumber(a)} $op ${formatNumber(b)}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}