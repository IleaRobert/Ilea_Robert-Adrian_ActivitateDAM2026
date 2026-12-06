package com.example.laborator4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ImprimantaDAO {

    @Insert
    void insertImprimanta(Imprimanta imprimanta);

    @Query("SELECT * FROM Imprimanta")
    List<Imprimanta> getAllImprimante();

    @Query("SELECT * FROM Imprimanta WHERE marca = :marcaCautata ")
    Imprimanta getImprimantaByMarca(String marcaCautata);

    @Update
    void update(Imprimanta imprimanta);

    @Delete
    void delete(Imprimanta imprimanta);
}
