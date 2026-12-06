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

/**
 * 话术池：App 自动生成到初始 30 条，播讲时随机取用；讲满一轮自动再补 3 条；
 * 用户改过的条目保留 edited 标记，自动补全只填空位，不覆盖用户修改。
 */
@Entity(tableName = "script_pool")
data class ScriptItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val text: String,
    val ts: Long = System.currentTimeMillis(),
    val edited: Boolean = false
)

@Dao
interface ScriptDao {
    @Query("SELECT * FROM script_pool ORDER BY edited DESC, id ASC")
    suspend fun all(): List<ScriptItem>

    @Query("SELECT COUNT(*) FROM script_pool")
    suspend fun count(): Int

    /** 随机取一条；优先取未讲过的由 ViewModel 层过滤 */
    @Query("SELECT * FROM script_pool ORDER BY RANDOM() LIMIT 1")
    suspend fun random(): ScriptItem?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(items: List<ScriptItem>)

    @Query("UPDATE script_pool SET text = :text, edited = 1, ts = :ts WHERE id = :id")
    suspend fun updateText(id: Long, text: String, ts: Long)

    @Query("DELETE FROM script_pool")
    suspend fun clear()

    /** 信息变更时只丢弃 AI 原稿，用户手改过的条目保留 */
    @Query("DELETE FROM script_pool WHERE edited = 0")
    suspend fun clearEditedFalse()

    /** 清理原始 JSON 行（AI 返回未解析整体入库，口播会把 JSON 念出来） */
    @Query("DELETE FROM script_pool WHERE text LIKE '{%' OR text LIKE '[%' OR text LIKE '`%'")
    suspend fun purgeInvalid()
}

private val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS comment_history (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "user TEXT NOT NULL, text TEXT NOT NULL, reply TEXT, " +
                "ts INTEGER NOT NULL, platform TEXT NOT NULL)"
        )
    }
}

private val MIGRATION_2_3 = object : Migration(2, 3) {
    override fun migrate(db: SupportSQLiteDatabase) {
        // 必须与 ScriptItem entity 完全一致：无 DEFAULT、无额外索引
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS script_pool (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "text TEXT NOT NULL, ts INTEGER NOT NULL, edited INTEGER NOT NULL)"
        )
    }
}

@Database(entities = [Product::class, CommentHistory::class, ScriptItem::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun commentHistoryDao(): CommentHistoryDao
    abstract fun scriptDao(): ScriptDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(ctx: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                ctx.applicationContext,
                AppDatabase::class.java,
                "tuptup_speech.db"
            ).addMigrations(MIGRATION_1_2, MIGRATION_2_3).build().also { INSTANCE = it }
        }
    }
}
