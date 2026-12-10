package com.example.basic_project;

import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.MutableData;
import com.google.firebase.database.Transaction;

public class BookingHelper {

    // מנסה להזמין שעה מסוימת ומונע מצב של שתי לקוחות על אותה שעה
    public static void bookSlotSafely(String businessId, String date, String slotKey,
                                      String clientId, TextView statusView) {

        DatabaseReference slotRef = FirebaseDatabase.getInstance()
                .getReference("appointments")
                .child(businessId)
                .child(date)
                .child(slotKey);

        slotRef.runTransaction(new Transaction.Handler() {
            @NonNull
            @Override
            public Transaction.Result doTransaction(@NonNull MutableData currentData) {
                // בודקים בענן אם המשבצת כבר תפוסה
                String currentBookedBy = currentData.child("bookedBy").getValue(String.class);
                if (currentBookedBy != null && !currentBookedBy.isEmpty()) {
                    // מישהי כבר תפסה את השעה – מבטלים את הטרנזקציה
                    return Transaction.abort();
                }

                // השעה פנויה – נועלים אותה על שם הלקוחה הנוכחית
                currentData.child("status").setValue("booked");
                currentData.child("bookedBy").setValue(clientId);
                return Transaction.success(currentData);
            }

            @Override
            public void onComplete(@Nullable DatabaseError error, boolean committed,
                                   @Nullable DataSnapshot currentData) {
                if (error != null) {
                    statusView.setText("בעיית תקשורת, נסי שוב.");
                } else if (committed) {
                    statusView.setText("התור נקבע בהצלחה!");
                } else {
                    statusView.setText("השעה נתפסה מוקדם יותר, אנא בחרי שעה אחרת.");
                }
            }
        });
    }
}