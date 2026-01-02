package com.example.todoapp.presenter.create

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.core.util.Pair
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.todoapp.R
import com.example.todoapp.appComponent
import com.example.todoapp.databinding.FragmentCreateTaskBinding
import com.example.todoapp.di.viewModel.ViewModelFactory
import com.google.android.material.datepicker.MaterialDatePicker
import dev.androidbroadcast.vbpd.viewBinding
import javax.inject.Inject

class CreateTaskFragment: Fragment(R.layout.fragment_create_task) {
    private val binding: FragmentCreateTaskBinding by viewBinding(FragmentCreateTaskBinding::bind)

    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    private val viewModel: CreateViewModel by viewModels { viewModelFactory }

    private val dateRangePicker = MaterialDatePicker.Builder.dateRangePicker()
        .setSelection(
            Pair(
                MaterialDatePicker.todayInUtcMilliseconds(),
                MaterialDatePicker.todayInUtcMilliseconds()+ 7*86400*100,
            )
        )
        .build()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.newTaskToolbar.setNavigationOnClickListener {
            findNavController().popBackStack()
        }

        binding.newTaskButtonPickDate.setOnClickListener {
            dateRangePicker.show(childFragmentManager, null)
        }

        dateRangePicker.addOnPositiveButtonClickListener {
            viewModel.saveDates(
                start = it.first,
                end = it.second
            )

            val formatter = java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.getDefault())
            val startString = formatter.format(java.util.Date(it.first))
            val endString = formatter.format(java.util.Date(it.second))

            binding.newTaskDateInterval.editText?.setText("$startString - $endString")
        }

        binding.newTaskToolbar.setOnMenuItemClickListener {
            val title = binding.newTaskTitle.editText?.text.toString()
            val description = binding.newTaskDescription.editText?.text.toString()
            val dateText = binding.newTaskDateInterval.editText?.text.toString()

            if (title.isBlank() || description.isBlank() || dateText.isBlank()) {
                android.widget.Toast.makeText(requireContext(), "Эээ поля заполни да", android.widget.Toast.LENGTH_SHORT).show()
            } else {
                viewModel.createTask(title, description)
                findNavController().popBackStack()
            }
            true
        }
    }
    override fun onAttach(context: Context) {
        context.appComponent.inject(this)
        super.onAttach(context)
    }
}