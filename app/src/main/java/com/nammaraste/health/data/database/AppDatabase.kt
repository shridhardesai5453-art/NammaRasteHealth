package com.nammaraste.health.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.nammaraste.health.data.model.Contractor
import com.nammaraste.health.data.model.DamageReport
import com.nammaraste.health.data.model.Road
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [Road::class, Contractor::class, DamageReport::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun roadDao(): RoadDao
    abstract fun contractorDao(): ContractorDao
    abstract fun damageReportDao(): DamageReportDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "namma_raste_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateSampleData(database)
                }
            }
        }

        suspend fun populateSampleData(database: AppDatabase) {
            val contractorDao = database.contractorDao()
            val roadDao = database.roadDao()

            val contractors = listOf(
                Contractor(1, "Rajesh Kumar", "Kumar Constructions", "9876543210", "rajesh@kumar.com", "KA-CON-001", 4, 4.2f),
                Contractor(2, "Suresh Patil", "Patil Builders", "9845123456", "suresh@patil.com", "KA-CON-002", 4, 3.8f),
                Contractor(3, "Mahesh Gowda", "Gowda Infra", "9900112233", "mahesh@gowda.com", "KA-CON-003", 4, 4.5f),
                Contractor(4, "Venkatesh Reddy", "Reddy Roads", "9741236540", "venky@reddy.com", "KA-CON-004", 4, 4.0f),
                Contractor(5, "Prakash Naik", "Naik Constructions", "9632587410", "prakash@naik.com", "KA-CON-005", 4, 3.5f),
                Contractor(6, "Anand Hegde", "Hegde Builders", "9512347860", "anand@hegde.com", "KA-CON-006", 4, 4.1f),
                Contractor(7, "Ravi Kulkarni", "Kulkarni Infra", "9423158790", "ravi@kulkarni.com", "KA-CON-007", 4, 3.9f),
                Contractor(8, "Srinivas Rao", "Rao Constructions", "9334269810", "srini@rao.com", "KA-CON-008", 4, 4.3f),
                Contractor(9, "Basappa Lingayat", "Lingayat Roads", "9245370920", "basa@lingayat.com", "KA-CON-009", 4, 3.7f),
                Contractor(10, "Manjunath Shetty", "Shetty Infra", "9156481030", "manju@shetty.com", "KA-CON-010", 4, 4.4f),
                Contractor(11, "Girish Nair", "Nair Constructions", "9067592140", "girish@nair.com", "KA-CON-011", 4, 3.6f),
                Contractor(12, "Harish Joshi", "Joshi Builders", "8978603250", "harish@joshi.com", "KA-CON-012", 4, 4.0f),
                Contractor(13, "Lokesh Desai", "Desai Roads", "8889714360", "lokesh@desai.com", "KA-CON-013", 4, 4.2f),
                Contractor(14, "Naveen Patil", "Patil Infra", "8790825470", "naveen@patil.com", "KA-CON-014", 4, 3.8f),
                Contractor(15, "Umesh Bhat", "Bhat Constructions", "8601936580", "umesh@bhat.com", "KA-CON-015", 4, 4.1f),
                Contractor(16, "Krishnamurthy", "KM Roads", "8512047690", "km@roads.com", "KA-CON-016", 4, 3.9f),
                Contractor(17, "Santosh Kumar", "SK Builders", "8423158700", "santosh@sk.com", "KA-CON-017", 4, 4.3f),
                Contractor(18, "Devaraj Urs", "Urs Infra", "8334269810", "deva@urs.com", "KA-CON-018", 4, 3.7f),
                Contractor(19, "Fakeerappa", "Fakeer Roads", "8245370920", "fakeer@roads.com", "KA-CON-019", 4, 4.0f),
                Contractor(20, "Yellappa Nayak", "Nayak Constructions", "8156481030", "yella@nayak.com", "KA-CON-020", 4, 4.2f),
                Contractor(21, "Chandrashekhar", "CS Infra", "8067592140", "cs@infra.com", "KA-CON-021", 4, 3.8f),
                Contractor(22, "Thimmappa", "TM Roads", "7978603250", "thimma@roads.com", "KA-CON-022", 4, 4.1f),
                Contractor(23, "Somashekhar", "SS Builders", "7889714360", "soma@ss.com", "KA-CON-023", 4, 3.6f),
                Contractor(24, "Ramachandra", "RC Constructions", "7790825470", "rama@rc.com", "KA-CON-024", 4, 4.4f),
                Contractor(25, "Virupaksha", "VP Infra", "7601936580", "viru@vp.com", "KA-CON-025", 4, 3.9f),
                Contractor(26, "Nagabhushan", "NB Roads", "7512047690", "naga@nb.com", "KA-CON-026", 4, 4.2f),
                Contractor(27, "Shivakumar", "SK Roads", "7423158700", "shiva@sk.com", "KA-CON-027", 4, 3.8f),
                Contractor(28, "Mahalingappa", "ML Builders", "7334269810", "maha@ml.com", "KA-CON-028", 4, 4.0f),
                Contractor(29, "Basavaiah", "BV Infra", "7245370920", "basa@bv.com", "KA-CON-029", 4, 3.7f),
                Contractor(30, "Siddappa", "SD Roads", "7156481030", "sidda@sd.com", "KA-CON-030", 4, 4.3f)
            )
            contractorDao.insertAllContractors(contractors)

            val roads = listOf(
                // 1. Bengaluru Urban
                Road(1, "Yelahanka Outer Ring Road", "Yelahanka", "Bengaluru North", "Bengaluru Urban", 6.2, "2023-01-10", "2028-01-10", 1, 13.1007, 77.5963, 13.0645, 77.5937, 82),
                Road(2, "Whitefield Village Link", "Whitefield", "Bengaluru East", "Bengaluru Urban", 5.4, "2021-06-15", "2026-06-15", 1, 12.9698, 77.7499, 12.9876, 77.7234, 55),

                // 2. Bengaluru Rural
                Road(3, "Devanahalli Village Link", "Devanahalli", "Devanahalli", "Bengaluru Rural", 5.7, "2023-01-10", "2028-01-10", 2, 13.2468, 77.7114, 13.2701, 77.7389, 72),
                Road(4, "Doddaballapur Rural Road", "Doddaballapur", "Doddaballapur", "Bengaluru Rural", 8.3, "2021-06-15", "2026-06-15", 2, 13.2956, 77.5372, 13.3234, 77.5689, 45),

                // 3. Chikkaballapur
                Road(5, "Sidlaghatta Main Road", "Sidlaghatta", "Chikkaballapur", "Chikkaballapur", 8.2, "2021-06-20", "2026-06-20", 3, 13.3892, 77.8651, 13.4123, 77.9012, 91),
                Road(6, "Bagepalli Link Road", "Bagepalli", "Bagepalli", "Chikkaballapur", 6.8, "2022-09-12", "2027-09-12", 3, 13.7823, 77.7912, 13.8234, 77.8456, 38),

                // 4. Kolar
                Road(7, "Kolar-Malur Road", "Kolar", "Malur", "Kolar", 12.5, "2022-03-15", "2027-03-15", 4, 13.1367, 78.1324, 13.0034, 77.9456, 85),
                Road(8, "Bangarpet Village Link", "Bangarpet", "Bangarpet", "Kolar", 7.4, "2020-08-20", "2025-08-20", 4, 12.9912, 78.1823, 13.0234, 78.2156, 29),

                // 5. Tumkur
                Road(9, "Tumkur-Tiptur Road", "Tumkur", "Tiptur", "Tumkur", 14.2, "2022-05-10", "2027-05-10", 5, 13.3415, 77.1012, 13.2612, 76.9823, 78),
                Road(10, "Madhugiri Rural Link", "Madhugiri", "Madhugiri", "Tumkur", 9.1, "2021-03-25", "2026-03-25", 5, 13.6634, 77.2145, 13.6912, 77.2489, 43),

                // 6. Ramanagara
                Road(11, "Kanakapura Village Road", "Kanakapura", "Kanakapura", "Ramanagara", 11.3, "2023-02-14", "2028-02-14", 6, 12.5478, 77.4156, 12.5712, 77.4489, 82),
                Road(12, "Magadi Rural Link", "Magadi", "Magadi", "Ramanagara", 6.5, "2020-10-05", "2025-10-05", 6, 12.9567, 77.2234, 12.9812, 77.2567, 29),

                // 7. Mandya
                Road(13, "Mandya-Maddur Road", "Mandya", "Maddur", "Mandya", 13.7, "2022-07-20", "2027-07-20", 7, 12.5234, 76.8956, 12.5967, 77.0123, 74),
                Road(14, "Nagamangala Village Link", "Nagamangala", "Nagamangala", "Mandya", 8.9, "2021-04-12", "2026-04-12", 7, 12.8212, 76.7534, 12.8489, 76.7867, 51),

                // 8. Mysuru
                Road(15, "Mysuru-Nanjangud Road", "Mysuru", "Nanjangud", "Mysuru", 16.4, "2023-03-08", "2028-03-08", 8, 12.2956, 76.6234, 12.1123, 76.6789, 89),
                Road(16, "Hunsur Rural Road", "Hunsur", "Hunsur", "Mysuru", 10.2, "2020-12-15", "2025-12-15", 8, 12.3034, 76.2912, 12.3267, 76.3245, 33),

                // 9. Chamarajanagara
                Road(17, "Kollegal Village Link", "Kollegal", "Kollegal", "Chamarajanagara", 7.8, "2022-11-20", "2027-11-20", 9, 12.1578, 77.1123, 12.1812, 77.1456, 67),
                Road(18, "Gundlupet Rural Road", "Gundlupet", "Gundlupet", "Chamarajanagara", 9.3, "2021-08-10", "2026-08-10", 9, 11.8123, 76.6834, 11.8356, 76.7167, 44),

                // 10. Hassan
                Road(19, "Hassan-Sakleshpur Road", "Hassan", "Sakleshpur", "Hassan", 18.6, "2023-04-15", "2028-04-15", 10, 13.0034, 76.1012, 12.9267, 75.7823, 81),
                Road(20, "Belur Village Link", "Belur", "Belur", "Hassan", 6.2, "2020-06-25", "2025-06-25", 10, 13.1634, 75.8656, 13.1867, 75.8989, 27),

                // 11. Kodagu
                Road(21, "Madikeri Rural Road", "Madikeri", "Madikeri", "Kodagu", 8.7, "2022-09-05", "2027-09-05", 11, 12.4234, 75.7356, 12.4467, 75.7689, 76),
                Road(22, "Virajpet Village Link", "Virajpet", "Virajpet", "Kodagu", 11.4, "2021-07-18", "2026-07-18", 11, 12.1678, 75.8034, 12.1912, 75.8367, 58),

                // 12. Dakshina Kannada
                Road(23, "Mangaluru-Bantwal Road", "Mangaluru", "Bantwal", "Dakshina Kannada", 15.8, "2023-05-20", "2028-05-20", 12, 12.8678, 74.8434, 12.7234, 74.9967, 92),
                Road(24, "Puttur Rural Link", "Puttur", "Puttur", "Dakshina Kannada", 9.5, "2020-09-14", "2025-09-14", 12, 12.7634, 75.2012, 12.7867, 75.2345, 36),

                // 13. Udupi
                Road(25, "Udupi-Kundapur Road", "Udupi", "Kundapur", "Udupi", 17.3, "2022-06-08", "2027-06-08", 13, 13.3412, 74.7456, 13.6234, 74.6912, 79),
                Road(26, "Karkala Village Link", "Karkala", "Karkala", "Udupi", 7.6, "2021-10-22", "2026-10-22", 13, 13.2056, 74.9934, 13.2289, 75.0267, 48),

                // 14. Uttara Kannada
                Road(27, "Karwar-Ankola Road", "Karwar", "Ankola", "Uttara Kannada", 19.2, "2023-06-12", "2028-06-12", 14, 14.8134, 74.1256, 14.6678, 74.2989, 84),
                Road(28, "Sirsi Rural Link", "Sirsi", "Sirsi", "Uttara Kannada", 10.8, "2020-07-30", "2025-07-30", 14, 14.6212, 74.8356, 14.6445, 74.8689, 22),

                // 15. Shivamogga
                Road(29, "Shivamogga-Sagara Road", "Shivamogga", "Sagara", "Shivamogga", 16.7, "2022-08-18", "2027-08-18", 15, 13.9278, 75.5634, 14.1734, 75.0212, 71),
                Road(30, "Bhadravati Village Link", "Bhadravati", "Bhadravati", "Shivamogga", 8.4, "2021-05-28", "2026-05-28", 15, 13.8534, 75.7012, 13.8767, 75.7345, 53),

                // 16. Chikkamagaluru
                Road(31, "Chikkamagaluru-Kadur Road", "Chikkamagaluru", "Kadur", "Chikkamagaluru", 14.9, "2023-07-05", "2028-07-05", 16, 13.3178, 75.7734, 13.5534, 76.0112, 87),
                Road(32, "Mudigere Rural Link", "Mudigere", "Mudigere", "Chikkamagaluru", 7.1, "2020-11-18", "2025-11-18", 16, 13.1312, 75.6334, 13.1545, 75.6667, 41),

                // 17. Davanagere
                Road(33, "Davanagere-Harihar Road", "Davanagere", "Harihar", "Davanagere", 13.5, "2022-10-25", "2027-10-25", 17, 14.4678, 75.9234, 14.5312, 75.7256, 69),
                Road(34, "Channagiri Village Link", "Channagiri", "Channagiri", "Davanagere", 9.7, "2021-09-14", "2026-09-14", 17, 14.0234, 75.9212, 14.0467, 75.9545, 35),

                // 18. Chitradurga
                Road(35, "Chitradurga-Hiriyur Road", "Chitradurga", "Hiriyur", "Chitradurga", 15.6, "2023-08-10", "2028-08-10", 18, 14.2278, 76.3934, 13.9434, 76.6112, 77),
                Road(36, "Molakalmuru Rural Link", "Molakalmuru", "Molakalmuru", "Chitradurga", 8.8, "2020-04-22", "2025-04-22", 18, 14.7134, 76.7412, 14.7367, 76.7745, 24),

                // 19. Ballari
                Road(37, "Ballari-Hospet Road", "Ballari", "Hospet", "Ballari", 17.4, "2022-12-08", "2027-12-08", 19, 15.1478, 76.9234, 15.2712, 76.3856, 83),
                Road(38, "Sandur Village Link", "Sandur", "Sandur", "Ballari", 6.9, "2021-11-05", "2026-11-05", 19, 15.0834, 76.5512, 15.1067, 76.5845, 47),

                // 20. Vijayanagara
                Road(39, "Hampi Rural Road", "Hampi", "Hosapete", "Vijayanagara", 11.8, "2023-09-15", "2028-09-15", 20, 15.3350, 76.4600, 15.2712, 76.3856, 90),
                Road(40, "Hadagali Village Link", "Hadagali", "Hadagali", "Vijayanagara", 8.3, "2020-05-28", "2025-05-28", 20, 14.9834, 75.9312, 15.0067, 75.9645, 32),

                // 21. Koppal
                Road(41, "Koppal-Gangavathi Road", "Koppal", "Gangavathi", "Koppal", 16.1, "2022-03-18", "2027-03-18", 21, 15.3534, 76.1534, 15.4312, 76.5312, 66),
                Road(42, "Kushtagi Rural Link", "Kushtagi", "Kushtagi", "Koppal", 9.4, "2021-12-10", "2026-12-10", 21, 15.7534, 76.1912, 15.7767, 76.2245, 39),

                // 22. Gadag
                Road(43, "Gadag-Ron Road", "Gadag", "Ron", "Gadag", 12.7, "2023-10-20", "2028-10-20", 22, 15.4234, 75.6234, 15.7034, 75.7112, 75),
                Road(44, "Nargund Village Link", "Nargund", "Nargund", "Gadag", 7.5, "2020-08-15", "2025-08-15", 22, 15.7212, 75.3834, 15.7445, 75.4167, 26),

                // 23. Dharwad
                Road(45, "Dharwad-Hubli Road", "Dharwad", "Hubli", "Dharwad", 14.3, "2022-04-25", "2027-04-25", 23, 15.4589, 75.0078, 15.3478, 75.1378, 80),
                Road(46, "Kalghatgi Rural Link", "Kalghatgi", "Kalghatgi", "Dharwad", 8.6, "2021-02-18", "2026-02-18", 23, 15.1834, 74.9712, 15.2067, 75.0045, 49),

                // 24. Belagavi
                Road(47, "Belagavi-Gokak Road", "Belagavi", "Gokak", "Belagavi", 19.8, "2023-11-05", "2028-11-05", 24, 15.8634, 74.4956, 16.1634, 74.6189, 86),
                Road(48, "Chikodi Village Link", "Chikodi", "Chikodi", "Belagavi", 7.2, "2020-03-12", "2025-03-12", 24, 16.4334, 74.5812, 16.4567, 74.6145, 31),

                // 25. Vijayapura
                Road(49, "Vijayapura-Indi Road", "Vijayapura", "Indi", "Vijayapura", 15.9, "2022-05-30", "2027-05-30", 25, 16.8278, 75.7134, 17.1778, 75.9934, 63),
                Road(50, "Sindagi Rural Link", "Sindagi", "Sindagi", "Vijayapura", 9.8, "2021-08-22", "2026-08-22", 25, 16.9134, 76.2312, 16.9367, 76.2645, 42),

                // 26. Bagalkot
                Road(51, "Bagalkot-Jamkhandi Road", "Bagalkot", "Jamkhandi", "Bagalkot", 13.4, "2023-12-10", "2028-12-10", 26, 16.1834, 75.6934, 16.5034, 75.3112, 73),
                Road(52, "Mudhol Village Link", "Mudhol", "Mudhol", "Bagalkot", 8.1, "2020-10-28", "2025-10-28", 26, 16.3434, 75.2812, 16.3667, 75.3145, 37),

                // 27. Raichur
                Road(53, "Raichur-Manvi Road", "Raichur", "Manvi", "Raichur", 18.4, "2021-04-10", "2026-04-10", 27, 16.2120, 77.3566, 15.9912, 77.0534, 62),
                Road(54, "Sindhanur Village Link", "Sindhanur", "Sindhanur", "Raichur", 9.6, "2022-07-15", "2027-07-15", 27, 15.7712, 76.7568, 15.8234, 76.8912, 88),

                // 28. Yadgir
                Road(55, "Yadgir-Shorapur Road", "Yadgir", "Shorapur", "Yadgir", 14.6, "2022-06-20", "2027-06-20", 28, 16.7634, 77.1334, 16.5234, 76.7612, 57),
                Road(56, "Gurumitkal Village Link", "Gurumitkal", "Gurumitkal", "Yadgir", 7.9, "2021-01-15", "2026-01-15", 28, 16.4512, 77.1034, 16.4745, 77.1367, 23),

                // 29. Kalaburagi
                Road(57, "Kalaburagi-Aland Road", "Kalaburagi", "Aland", "Kalaburagi", 16.3, "2023-01-25", "2028-01-25", 29, 17.3278, 76.8234, 17.5578, 76.5834, 71),
                Road(58, "Jevargi Rural Link", "Jevargi", "Jevargi", "Kalaburagi", 8.5, "2020-09-08", "2025-09-08", 29, 17.0134, 76.7712, 17.0367, 76.8045, 34),

                // 30. Bidar
                Road(59, "Bidar-Basavakalyan Road", "Bidar", "Basavakalyan", "Bidar", 17.7, "2022-08-15", "2027-08-15", 30, 17.9134, 77.5134, 17.8734, 76.9512, 78),
                Road(60, "Humnabad Village Link", "Humnabad", "Humnabad", "Bidar", 9.2, "2021-06-28", "2026-06-28", 30, 17.7634, 76.9534, 17.7867, 76.9867, 46)
            )
            roadDao.insertAllRoads(roads)
        }
    }
}