package com.example.diplom

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.diplom.database.CostDetailsDto
import java.text.SimpleDateFormat
import java.util.Locale
import java.math.BigDecimal
import java.math.RoundingMode

class CostAdapter(private var costs: List<CostDetailsDto>, private val onEditClick: (CostDetailsDto) -> Unit) : RecyclerView.Adapter<CostAdapter.CostViewHolder>() {

    class CostViewHolder(itemView: View, private val onEditClick: (CostDetailsDto) -> Unit) : RecyclerView.ViewHolder(itemView) {
        private val textViewProjectName: TextView = itemView.findViewById(R.id.textViewProjectId)
        private val textViewSum: TextView = itemView.findViewById(R.id.textViewSum)
        private val textViewDescription: TextView = itemView.findViewById(R.id.textViewDescription)
        private val textViewEndDate: TextView = itemView.findViewById(R.id.textViewEndDate)
        private val textViewPlannedDate: TextView = itemView.findViewById(R.id.textViewPlannedDate)
        private val textViewLastUpdated: TextView = itemView.findViewById(R.id.textViewLastUpdated)
        private val textViewPaymentDate: TextView = itemView.findViewById(R.id.textViewPaymentDate)
        private val buttonEdit: Button = itemView.findViewById(R.id.buttonEdit)

        fun bind(cost: CostDetailsDto) {
            textViewProjectName.text = "Проект: ${cost.ProjectName}"
            textViewSum.text = "Сумма: ${cost.TotalAmount.setScale(2, RoundingMode.HALF_UP).toPlainString()}" // Форматирование BigDecimal
            textViewDescription.text = "Описание: ${cost.Description}"

            // Форматирование дат
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val inputDateFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())

            textViewEndDate.text = "Дата окончания: ${formatDate(cost.End_Date, inputDateFormat, dateFormat)}"
            textViewPlannedDate.text = "Дата планируемых затрат: ${formatDate(cost.Planned_Date, inputDateFormat, dateFormat)}"
            textViewLastUpdated.text = "Дата обновления: ${formatDate(cost.Last_Update, inputDateFormat, dateFormat)}"
            textViewPaymentDate.text = "Дата платежа: ${formatDate(cost.Payment_Date, inputDateFormat, dateFormat)}"

            buttonEdit.setOnClickListener { onEditClick(cost) }
        }

        private fun formatDate(dateString: String, inputFormat: SimpleDateFormat, outputFormat: SimpleDateFormat): String {
            return try {
                val date = inputFormat.parse(dateString)
                outputFormat.format(date)
            } catch (e: Exception) {
                dateString // Возвращаем оригинальную строку в случае ошибки
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cost, parent, false)
        return CostViewHolder(view, onEditClick)
    }

    override fun onBindViewHolder(holder: CostViewHolder, position: Int) {
        holder.bind(costs[position])
    }

    override fun getItemCount(): Int = costs.size

    fun updateCosts(newCosts: List<CostDetailsDto>) {
        costs = newCosts
        notifyDataSetChanged() // Уведомляем адаптер об изменениях
    }
}

