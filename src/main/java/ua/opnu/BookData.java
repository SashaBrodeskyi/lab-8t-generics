package ua.opnu;

public class BookData implements Comparable<BookData> {
    private final String title;
    private final String author;
    private final int reviews;
    private final double total;

    public BookData(String title, String author, int reviews, double total) {
        if (title == null || author == null) {
            throw new IllegalArgumentException("Назва та автор не можуть бути null");
        }
        if (reviews < 0) {
            throw new IllegalArgumentException("Кількість відгуків не може бути від'ємною");
        }
        this.title = title;
        this.author = author;
        this.reviews = reviews;
        this.total = total;
    }

    public double getRate() {
        return reviews == 0 ? 0.0 : total / reviews;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getReviews() {
        return reviews;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public int compareTo(BookData book) {
        int ratingComparison = Double.compare(book.getRate(), getRate());
        if (ratingComparison != 0) {
            return ratingComparison;
        }
        return title.compareTo(book.title);
    }

    @Override
    public String toString() {
        return title + " — " + author + " (рейтинг: " + getRate() + ")";
    }
}
