package com.vu.androidsqllite.activity;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.vu.androidsqllite.R;
import com.vu.androidsqllite.helper.SQLiteHelper;

public class SQLiteActivity extends AppCompatActivity {
    private Button insertBtn, updateBtn, deleteBtn, searchBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sqlite);
        this.insertBtn = findViewById(R.id.insertBtn);
        this.updateBtn = findViewById(R.id.updateBtn);
        this.deleteBtn = findViewById(R.id.deleteBtn);
        this.searchBtn = findViewById(R.id.searchBtn);

        insertBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                insertData();
            }
        });
        updateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                updateDate();
            }
        });
        deleteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteData();
            }
        });
        searchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                searchData();
            }
        });
    }

    private void insertData() {
        SQLiteHelper sqLiteHelper = SQLiteHelper.getInstance(this);
        SQLiteDatabase writableDatabase = sqLiteHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", "Vikash Udarsha");
        values.put("age", 20);
        writableDatabase.insert("student", null, values);


    }

    private void updateDate() {
        SQLiteHelper sqLiteHelper = SQLiteHelper.getInstance(this);
        SQLiteDatabase writableDatabase = sqLiteHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("age", 25);
        /// UPDATE `student` SET `age`=? WHERE `id`=?
        /// new String[]{1} ->Incorrect data passing (String array =! Integer value)
        /// new String[]{String.valueOf(1)}==> Passing parameters using String array
        ///  complete query ==> UPDATE `student` SET `age`=25 WHERE `id`=`1`;
        writableDatabase.update("student", values, "id=?",
                new String[]{String.valueOf(1)});
    }

    private void deleteData() {
        SQLiteHelper sqLiteHelper = SQLiteHelper.getInstance(this);
        SQLiteDatabase writableDatabse = sqLiteHelper.getWritableDatabase();
        int deleted = writableDatabse.delete("student", "id=?", new String[]{String.valueOf(1)});
        Log.d(SQLiteActivity.class.getSimpleName(), "deleteData: " + deleted);
    }

    private void searchData() {
        SQLiteHelper sqLiteHelper = SQLiteHelper.getInstance(this);
        SQLiteDatabase readableDatabse = sqLiteHelper.getReadableDatabase();
        Cursor cursor = readableDatabse.rawQuery("SELECT*FROM student", null);
        if (cursor.moveToFirst()) {
            do {


                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                Log.d(SQLiteActivity.class.getSimpleName(), "Student Name:" + name);
            }
            while (cursor.moveToNext());

        }
 cursor.close();
    }
}