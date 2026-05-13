const bookList = document.getElementById('book-list');

async function fetchBooks() {

    const response = await fetch('http://localhost:8080/books');
    const books = await response.json();

    books.forEach(book => {

        const div = document.createElement('div');
        div.className = 'book';

        div.innerHTML = `
            <h3>${book.title}</h3>
            <p>${book.author}</p>
            <p>₹${book.price}</p>
        `;

        bookList.appendChild(div);
    });
}

fetchBooks();
