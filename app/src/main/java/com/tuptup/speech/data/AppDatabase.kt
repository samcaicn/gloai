package com.tuptup.speech.data

import android.content.Context
import androidx.room.*
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Entity(tableName = "products")
data class Product(
    @PrimaryKey val id: String,
    val name: String,
    val points: String
)

@Dao
interface ProductDao {
    @Query("SELECT * FROM products ORDER BY id")
    suspend fun all(): List<Product>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: Product)

    @Query("DELETE FROM products WHERE id = :id")
    suspend fun delete(id: String)
}

/**
 * 评论历史 + 对应 AI 回复的持久化记录。
 * 每条评论一行；AI 回复生成后回填 [reply] 字段，保持一一对应。
 * App 重启/切后台/进程被杀后，历史仍在，供「数据 → 评论明细」三级页查看。
 */
@Entity(tableName = "comment_history")
data class CommentHistory(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val user: String,
    val text: String,
    val reply: String? = null,
    val ts: Long = System.currentTimeMillis(),
    val platform: String = ""
)

@Dao
interface CommentHistoryDao {
    /** 最近 500 条，按时间倒序（三级页按此展示） */
    @Query("SELECT * FROM comment_history ORDER BY ts DESC LIMIT 500")
    suspend fun recent(): List<CommentHistory>

    @Insert
    suspend fun insert(item: CommentHistory): Long

    /** AI 回复生成后回填到原评论行 */
    @Query("UPDATE comment_history SET reply = :reply WHERE id = :id")
    suspend fun setReply(id: Long, reply: String)

    @Query("DELETE FROM comment_history")
    suspend fun clear()

    @Query("SELECT COUNT(*) FROM comment_history")
    suspend fun count(): Int
}

private val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS comment_history (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "user TEXT NOT NULL, text TEXT NOT NULL, reply TEXT, " +
                "ts INTEGER NOT NULL, platform TEXT NOT NULL DEFAULT '')"
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS idx_comment_history_ts ON comment_history(ts DESC)")
    }
}

@Database(entities = [Product::class, CommentHistory::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun commentHistoryDao(): CommentHistoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(ctx: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                ctx.applicationContext,
                AppDatabase::class.java,
                "tuptup_speech.db"
            ).addMigrations(MIGRATION_1_2).build().also { INSTANCE = it }
        }
    }
}
