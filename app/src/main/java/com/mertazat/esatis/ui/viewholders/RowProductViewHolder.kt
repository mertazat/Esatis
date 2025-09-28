package com.mertazat.esatis.ui.viewholders

import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.mertazat.esatis.data.models.ProductModel
import com.mertazat.esatis.databinding.RowProductBinding

class RowProductViewHolder(val binding: RowProductBinding) : ViewHolder(binding.root) {
    fun setData(product: ProductModel) {
        binding.apply {
            productData = product
            executePendingBindings()
        }
    }
}