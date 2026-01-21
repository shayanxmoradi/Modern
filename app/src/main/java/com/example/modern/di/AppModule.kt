package com.example.modern.di

import android.app.Application
import androidx.room.Room
import com.example.modern.data.TaskDao
import com.example.modern.data.TaskDatabase
import com.example.modern.domain.repository.TaskRepository
import com.example.modern.domain.repository.TaskRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(app: Application): TaskDatabase =
        Room.databaseBuilder(
            app,
            TaskDatabase::class.java,
            "task_db"
        ).build()

    @Provides
    @Singleton
    fun provideTaskDao(db: TaskDatabase) = db.taskDao()

    @Provides
    @Singleton
    fun provideTaskRepository(dao: TaskDao): TaskRepository = TaskRepositoryImpl(dao)

}