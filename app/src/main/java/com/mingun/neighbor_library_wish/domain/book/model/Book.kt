package com.mingun.neighbor_library_wish.domain.book.model

data class Book (
    val isbn: String,
    val title: String,
    val author: String,
    val thumbnail: String,
    val libraryStatus: LibraryStatus = LibraryStatus.UNKNOWN
)

sealed class LibraryStatus {
    object UNKNOWN : LibraryStatus()
    data class AVAILABLE(val libraryName: String, val callno: String) : LibraryStatus()
    data class RENTED(val libraryName: String, val callno: String) : LibraryStatus()
    object NOT_FOUND : LibraryStatus()
}


