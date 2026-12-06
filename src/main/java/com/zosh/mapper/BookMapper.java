
package com.zosh.mapper;

import com.zosh.exception.BookException;
import com.zosh.model.Book;
import com.zosh.model.Genre;
import com.zosh.payload.dto.BookDTO;
import com.zosh.repository.GenreRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookMapper {

    private final GenreRepository genreRepository;

    // ENTITY TO DTO
    public BookDTO toDTO(Book book) {

        if (book == null) {
            return null;
        }

        Genre genre = book.getGenre();

        return BookDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .genreId(genre != null ? genre.getId() : null)
                .genreName(genre != null ? genre.getName() : null)
                .genreCode(genre != null ? genre.getCode() : null)
                .publisher(book.getPublisher())
                .publishedDate(book.getPublishedDate())
                .language(book.getLanguage())
                .pages(book.getPages())
                .description(book.getDescription())
                .totalCopies(book.getTotalCopies())
                .availableCopies(book.getAvailableCopies())
                .price(book.getPrice())
                .coverImageUrl(book.getCoverImageUrl())
                .active(book.getActive())
                .createdAt(book.getCreatedAt())
                .updatedAt(book.getUpdatedAt())
                .build();
    }

    // DTO TO ENTITY
    public Book toEntity(BookDTO dto) throws BookException {

        if (dto == null) {
            return null;
        }

        Book book = new Book();

        book.setId(dto.getId());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setPublisher(dto.getPublisher());
        book.setPublishedDate(dto.getPublishedDate());
        book.setLanguage(dto.getLanguage());
        book.setPages(dto.getPages());
        book.setDescription(dto.getDescription());
        book.setTotalCopies(dto.getTotalCopies());
        book.setAvailableCopies(dto.getAvailableCopies());
        book.setPrice(dto.getPrice());
        book.setCoverImageUrl(dto.getCoverImageUrl());
        book.setActive(dto.getActive());

        // Fetch Genre from database using genreId
        if (dto.getGenreId() != null) {

            Genre genre = genreRepository.findById(dto.getGenreId())
                    .orElseThrow(() -> new BookException(
                            "Genre with ID " + dto.getGenreId() + " not found"
                    ));

            book.setGenre(genre);
        }

        return book;
    }

    public void updateEntity(BookDTO dto, Book book) throws BookException {
        if (dto == null || book == null) {
            return;
        }

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());

        if(dto.getIsbn() != null) {
            Genre genre = genreRepository.findById(dto.getGenreId())
                    .orElseThrow(() -> new BookException("Genre with ID " + dto.getGenreId() + " not found"));
                    book.setGenre(genre);
        }
        book.setPublisher(dto.getPublisher());
        book.setPublishedDate(dto.getPublishedDate());
        book.setLanguage(dto.getLanguage());
        book.setPages(dto.getPages());
        book.setDescription(dto.getDescription());
        book.setTotalCopies(dto.getTotalCopies());
        book.setAvailableCopies(dto.getAvailableCopies());
        book.setPrice(dto.getPrice());
        book.setCoverImageUrl(dto.getCoverImageUrl());

        if(dto.getActive()!=null) {
            book.setActive(dto.getActive());
        }
    }
}
