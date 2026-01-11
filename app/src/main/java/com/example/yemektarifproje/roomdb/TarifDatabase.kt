package com.example.yemektarifproje.roomdb

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.yemektarifproje.model.Tarif
import com.example.yemektarifproje.roomdb.TarifDAO

@Database(entities = [Tarif::class], version = 1)
abstract class TarifDatabase : RoomDatabase() {
    abstract fun tarifDao() : TarifDAO
}