package com.zosh.service;

import com.zosh.exception.BookException;
import com.zosh.payload.dto.BookDTO;
import com.zosh.payload.request.BookSearchRequest;
import com.zosh.payload.response.PageResponse;

import java.util.List;

public interface BookService {

    BookDTO createBook(BookDTO bookDTO) throws BookException;
    List<BookDTO> createBooksBulk(List<BookDTO> bookDTOs) throws BookException;
    BookDTO getBookById(Long BookId) throws BookException;
    BookDTO getBookByISBN(String isbn) throws BookException;
    BookDTO updateBook(Long BookId,BookDTO bookDTO) throws BookException;
    void deleteBookById(Long BookId) throws BookException;
    void hardDeleteBook(Long BookId) throws BookException;

    PageResponse<BookDTO> searchBooksWithFilters(
            BookSearchRequest searchRequest
    );

    long getTotalActiveBooks();

    long getTotalAvailableBooks();
}
