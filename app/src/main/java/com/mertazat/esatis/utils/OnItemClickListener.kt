package com.mertazat.esatis.utils

import com.mertazat.esatis.data.models.ProductModel

interface OnItemClickListener {
    fun onItemClick(position: Int, product: ProductModel)
}