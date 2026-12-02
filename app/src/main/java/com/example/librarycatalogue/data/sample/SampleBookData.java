package com.example.librarycatalogue.data.sample;

import com.example.librarycatalogue.R;
import com.example.librarycatalogue.model.Book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class SampleBookData {
    private SampleBookData() {
    }

    public static List<Book> getBooks() {
        return new ArrayList<>(Arrays.asList(
                new Book(1, "Introduction to Algorithms", "Thomas H. Cormen, Charles E. Leiserson, Ronald L. Rivest, Clifford Stein",
                        "Computer Science", "A comprehensive introduction to the design and analysis of computer algorithms.",
                        R.drawable.cover_art_algorithms),
                new Book(2, "Computer Organization and Design", "David A. Patterson and John L. Hennessy",
                        "Computer Science", "An accessible introduction to computer architecture, processors, and memory systems.",
                        R.drawable.cover_art_computing),
                new Book(3, "Clean Code", "Robert C. Martin",
                        "Programming", "Practical principles and examples for writing readable, maintainable software.",
                        R.drawable.cover_art_code),
                new Book(4, "Design Patterns", "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides",
                        "Programming", "A catalogue of reusable object-oriented design patterns and their applications.",
                        R.drawable.cover_art_patterns),
                new Book(5, "The Art of Computer Programming, Volume 1", "Donald E. Knuth",
                        "Computer Science", "A foundational treatment of fundamental algorithms and the mathematics behind them.",
                        R.drawable.cover_art_featured),
                new Book(6, "Discrete Mathematics and Its Applications", "Kenneth H. Rosen",
                        "Mathematics", "Core discrete mathematics topics for computer science, including logic, sets, and graph theory.",
                        R.drawable.cover_art_discrete_math),
                new Book(7, "Calculus: Early Transcendentals", "James Stewart",
                        "Mathematics", "A problem-focused introduction to differential and integral calculus.",
                        R.drawable.cover_art_calculus),
                new Book(8, "Computer Networking: A Top-Down Approach", "James F. Kurose and Keith W. Ross",
                        "Networking", "An application-first exploration of modern computer networking protocols and systems.",
                        R.drawable.cover_art_topdown_network),
                new Book(9, "Computer Networks", "Andrew S. Tanenbaum and David J. Wetherall",
                        "Networking", "A broad introduction to network architecture, protocols, wireless systems, and security.",
                        R.drawable.cover_art_networks),
                new Book(10, "Database System Concepts", "Abraham Silberschatz, Henry F. Korth, and S. Sudarshan",
                        "Database", "Principles of relational databases, query languages, transactions, and storage systems.",
                        R.drawable.cover_art_database),
                new Book(11, "Fundamentals of Database Systems", "Ramez Elmasri and Shamkant B. Navathe",
                        "Database", "A detailed guide to database modelling, relational design, and database applications.",
                        R.drawable.cover_art_fundamentals_db),
                new Book(12, "Artificial Intelligence: A Modern Approach", "Stuart Russell and Peter Norvig",
                        "Artificial Intelligence", "An overview of intelligent agents, search, reasoning, learning, and AI applications.",
                        R.drawable.cover_art_ai),
                new Book(13, "Deep Learning", "Ian Goodfellow, Yoshua Bengio, and Aaron Courville",
                        "Artificial Intelligence", "An introduction to deep learning methods, neural networks, and representation learning.",
                        R.drawable.cover_art_deeplearning),
                new Book(14, "Engineering Mechanics: Statics", "R. C. Hibbeler",
                        "Engineering", "A structured introduction to force systems, equilibrium, and structural analysis.",
                        R.drawable.cover_art_engineering_statics),
                new Book(15, "Fundamentals of Electric Circuits", "Charles K. Alexander and Matthew N. O. Sadiku",
                        "Engineering", "Core techniques for analysing electric circuits, signals, and network behaviour.",
                        R.drawable.cover_art_circuits)
        ));
    }
}
