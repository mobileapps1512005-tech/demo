package com.example.barecode;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;


public class HospitalDataBase extends SQLiteOpenHelper {
    public static final int VERSION=1;
    public static final String DatabaseName="Hospital.DB";
    public HospitalDataBase(Context context) {
        super(context,DatabaseName,null,VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String Query="Create Table Hospital (id integer primary key autoincrement,name text,email text,phone text)";
        db.execSQL(Query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists Hospital");
    }
    public long InsertHospitalData(String name,String email,String phone){
        SQLiteDatabase sqLiteDatabase = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name",name);
        contentValues.put("email",email);
        contentValues.put("phone",phone);
        long l = sqLiteDatabase.insert("Hospital",null,contentValues);
       return l;
    }
    public Cursor GetAllHospitalData(int id){
        SQLiteDatabase sqLiteDatabase = this.getReadableDatabase();
        Cursor cursor = sqLiteDatabase.rawQuery("select * from Hospital where id=?",new String[]{String.valueOf(id)});
        return cursor;
    }
}
