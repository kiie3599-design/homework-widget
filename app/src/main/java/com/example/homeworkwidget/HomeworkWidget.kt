package com.example.homeworkwidget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.util.Calendar

class HomeworkWidget : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (id in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_homework)

            views.setTextViewText(R.id.tvHomework, "Математика: №12, Физика: §4")
            views.setTextViewText(R.id.tvSchedule, "1. Матем 2. Рус 3. Физра 4. Инфо")

            val minute = Calendar.getInstance().get(Calendar.MINUTE)
            val endLesson = 45 - (minute % 45)
            views.setTextViewText(R.id.tvCountdown, "До конца урока: $endLesson мин")

            appWidgetManager.updateAppWidget(id, views)
        }
    }
}
