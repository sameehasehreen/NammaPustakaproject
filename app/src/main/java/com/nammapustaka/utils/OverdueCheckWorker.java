package com.nammapustaka.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.*;
import com.nammapustaka.R;
import com.nammapustaka.data.db.AppDatabase;
import com.nammapustaka.data.db.entities.BorrowTransaction;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * WorkManager worker that runs daily at 8 AM and fires a notification
 * listing the number of overdue books.
 */
public class OverdueCheckWorker extends Worker {

    private static final String CHANNEL_ID = "overdue_channel";
    private static final int NOTIF_ID = 1001;

    public OverdueCheckWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        AppDatabase db = AppDatabase.getInstance(getApplicationContext());
        List<BorrowTransaction> overdue = db.transactionDao()
                .getOverdueTransactionsSync(System.currentTimeMillis());

        if (!overdue.isEmpty()) {
            sendNotification(overdue.size());
        }
        return Result.success();
    }

    private void sendNotification(int count) {
        NotificationManager nm = (NotificationManager)
                getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "Overdue Books", NotificationManager.IMPORTANCE_DEFAULT);
            nm.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_book_notification)
                .setContentTitle("ನಮ್ಮ ಪುಸ್ತಕ — Overdue Alert")
                .setContentText(count + " book(s) are overdue. Please check the dashboard.")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);

        nm.notify(NOTIF_ID, builder.build());
    }

    /** Schedule the worker to run every day. Call once from Application or MainActivity. */
    public static void scheduleDaily(Context context) {
        PeriodicWorkRequest workRequest = new PeriodicWorkRequest.Builder(
                OverdueCheckWorker.class, 1, TimeUnit.DAYS)
                .setInitialDelay(computeInitialDelay(), TimeUnit.MILLISECONDS)
                .build();

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                "overdue_check",
                ExistingPeriodicWorkPolicy.KEEP,
                workRequest
        );
    }

    /** Compute delay until next 8 AM. */
    private static long computeInitialDelay() {
        java.util.Calendar now = java.util.Calendar.getInstance();
        java.util.Calendar next8am = java.util.Calendar.getInstance();
        next8am.set(java.util.Calendar.HOUR_OF_DAY, 8);
        next8am.set(java.util.Calendar.MINUTE, 0);
        next8am.set(java.util.Calendar.SECOND, 0);
        if (next8am.before(now)) next8am.add(java.util.Calendar.DAY_OF_MONTH, 1);
        return next8am.getTimeInMillis() - now.getTimeInMillis();
    }
}
