package com.example.laborator4;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Imprimanta.class}, version = 1)
public abstract class ImprimantaDatabase extends RoomDatabase {
    public abstract ImprimantaDAO imprimantaDAO();
}
