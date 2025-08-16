package com.example.session06.repository;

import com.example.session06.model.Movie;
import com.example.session06.util.ConnectionDB;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Repository
public class MovieRepository {

    public List<Movie> findAll() {
        Connection conn = null;
        CallableStatement callSt = null;
        List<Movie> movies = new ArrayList<>();
        try{
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call find_all_movie()}");
            ResultSet rs = callSt.executeQuery();
            while(rs.next()){
                Movie movie = new Movie();
                movie.setId(rs.getLong("id"));
                movie.setTitle(rs.getString("title"));
                movie.setDirector(rs.getString("director"));
                movie.setGenre(rs.getString("genre"));
                movie.setDescription(rs.getString("description"));
                movie.setDuration(rs.getInt("duration"));
                movie.setLanguage(rs.getString("language"));
                movies.add(movie);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return movies;
    }

    public void save(Movie movie){
        try {
            Connection conn = ConnectionDB.openConnection();
            CallableStatement callSt = conn.prepareCall("{call AddMovie(?,?,?,?,?,?)}");
            callSt.setString(1, movie.getTitle());
            callSt.setString(2, movie.getDirector());
            callSt.setString(3, movie.getGenre());
            callSt.setString(4, movie.getDescription());
            callSt.setInt(5, movie.getDuration());
            callSt.setString(6, movie.getLanguage());
            callSt.executeUpdate();

        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public Movie findById(long id){
        Connection conn = null;
        CallableStatement callSt = null;
        Movie movie = null;
        try{
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call find_movie_by_id(?)}");
            callSt.setLong(1, id);
            ResultSet rs = callSt.executeQuery();
            while(rs.next()){
                movie = new Movie();
                movie.setId(rs.getLong("id"));
                movie.setTitle(rs.getString("title"));
                movie.setDirector(rs.getString("director"));
                movie.setGenre(rs.getString("genre"));
                movie.setDescription(rs.getString("description"));
                movie.setDuration(rs.getInt("duration"));
                movie.setLanguage(rs.getString("language"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return movie;
    }

    public void update(Movie movie){
        Connection conn = null;
        CallableStatement callSt = null;
        try {
           conn = ConnectionDB.openConnection();
           callSt = conn.prepareCall("{call Update_movie(?,?,?,?,?,?,?)}");
           callSt.setLong(1, movie.getId());
           callSt.setString(2, movie.getTitle());
           callSt.setString(3, movie.getDirector());
           callSt.setString(4, movie.getGenre());
           callSt.setString(5, movie.getDescription());
           callSt.setInt(6, movie.getDuration());
           callSt.setString(7, movie.getLanguage());
           callSt.executeUpdate();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void delete(Long id){
        Connection conn = null;
        CallableStatement callSt = null;
        try {
            conn = ConnectionDB.openConnection();
            callSt = conn.prepareCall("{call delete_movie(?)}");
            callSt.setLong(1, id);
            callSt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
