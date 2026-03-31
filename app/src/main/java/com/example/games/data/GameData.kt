package com.example.games.data
import com.example.games.model.Category
import com.example.games.model.Game


object GameData{
    fun getCategories(): ArrayList<Category> {

        val games1 = arrayListOf(
            Game(
                "BGMI",
                "https://feeds.abplive.com/onecms/images/uploaded-images/2021/11/26/603300006bedda51c709f4d3e4c88e44_original.png",
                4.5f,
                isFree = true),
            Game("Free Fire",
            "https://sm.ign.com/ign_in/screenshot/default/garena-free-fire_734y.jpg",
            4.3f,
            true),
            Game(
                "Asphalt 9",
                "https://mkt-web.gameloft.com/static/4064951ee135480e3c20b8f4fe87a4cd.jpg",
                4.6f,
                true),
            Game("Hitman Sniper",
                "https://m.media-amazon.com/images/M/MV5BYjA0OTM5ZTgtMjc4OS00ZTlkLWJiMTUtNmU2MWQwNWY4MmE1XkEyXkFqcGc@._V1_.jpg",
                4.4f,
                false),
            Game("Minecraft",
                "https://m.media-amazon.com/images/I/81gsSy5r13L.png",
                4.7f,
                false),
            Game("GTA Vice City",
                "https://upload.wikimedia.org/wikipedia/en/c/ce/Vice-city-cover.jpg",
                4.8f,
                false),
            Game("Hitman Sniper",
                "https://m.media-amazon.com/images/M/MV5BYjA0OTM5ZTgtMjc4OS00ZTlkLWJiMTUtNmU2MWQwNWY4MmE1XkEyXkFqcGc@._V1_.jpg",
                4.4f,
                false),
            Game("Free Fire",
                "https://sm.ign.com/ign_in/screenshot/default/garena-free-fire_734y.jpg",
                4.3f,
                true)

        )
        val games2 = arrayListOf(
            Game("Minecraft",
                "https://m.media-amazon.com/images/I/81gsSy5r13L.png",
                4.7f,
                false),
            Game("GTA Vice City",
                "https://upload.wikimedia.org/wikipedia/en/c/ce/Vice-city-cover.jpg",
                4.8f,
                false),
            Game("Hitman Sniper",
                "https://m.media-amazon.com/images/M/MV5BYjA0OTM5ZTgtMjc4OS00ZTlkLWJiMTUtNmU2MWQwNWY4MmE1XkEyXkFqcGc@._V1_.jpg",
                4.4f,
                false),
            Game("Free Fire",
                "https://sm.ign.com/ign_in/screenshot/default/garena-free-fire_734y.jpg",
                4.3f,
                true),
            Game(
                "BGMI",
                "https://feeds.abplive.com/onecms/images/uploaded-images/2021/11/26/603300006bedda51c709f4d3e4c88e44_original.png",
                4.5f,
                isFree = true),
            Game("Free Fire",
                "https://sm.ign.com/ign_in/screenshot/default/garena-free-fire_734y.jpg",
                4.3f,
                true),
            Game(
                "Asphalt 9",
                "https://mkt-web.gameloft.com/static/4064951ee135480e3c20b8f4fe87a4cd.jpg",
                4.6f,
                true),
            Game("Hitman Sniper",
                "https://m.media-amazon.com/images/M/MV5BYjA0OTM5ZTgtMjc4OS00ZTlkLWJiMTUtNmU2MWQwNWY4MmE1XkEyXkFqcGc@._V1_.jpg",
                4.4f,
                false),
            Game("Minecraft",
                "https://m.media-amazon.com/images/I/81gsSy5r13L.png",
                4.7f,
                false)
        )
        val games3 = arrayListOf(
            Game("Call of Duty","https://www.callofduty.com/content/dam/atvi/callofduty/cod-touchui/store/games/bo6/Store_BO6PDP_Hero.webp",4.6f,true),
            Game("Modern Combat","https://webfac-staging.s3.ap-southeast-1.amazonaws.com/product-pages-cms/staging/assets/MC_5_exclusive_content4_HQ_53429fa161.jpg",4.4f,true),

            Game("Hitman Sniper",
                "https://m.media-amazon.com/images/M/MV5BYjA0OTM5ZTgtMjc4OS00ZTlkLWJiMTUtNmU2MWQwNWY4MmE1XkEyXkFqcGc@._V1_.jpg",
                4.4f,
                false),
            Game("Hitman Sniper",
                "https://m.media-amazon.com/images/M/MV5BYjA0OTM5ZTgtMjc4OS00ZTlkLWJiMTUtNmU2MWQwNWY4MmE1XkEyXkFqcGc@._V1_.jpg",
                4.4f,
                false)
        )

        val games4 = arrayListOf(
            Game("Subway Surfers","https://img.poki-cdn.com/cdn-cgi/image/q=78,scq=50,width=1200,height=1200,fit=cover,f=png/9e89c8fe71f2e1179437b6b6d7e3a5a1/subway-surfers.png",4.5f,true),
            Game("Temple Run","https://img.poki-cdn.com/cdn-cgi/image/q=78,scq=50,width=204,height=204,fit=cover,f=auto/49cd11d149a763c01cc6cc117fe57a00/temple-run.png",4.3f,true),
            Game("Hitman Sniper",
                "https://m.media-amazon.com/images/M/MV5BYjA0OTM5ZTgtMjc4OS00ZTlkLWJiMTUtNmU2MWQwNWY4MmE1XkEyXkFqcGc@._V1_.jpg",
                4.4f,
                false),
            Game("Call of Duty","https://www.callofduty.com/content/dam/atvi/callofduty/cod-touchui/store/games/bo6/Store_BO6PDP_Hero.webp",4.6f,true),
        )

        val games5 = arrayListOf(
            Game("Clash of Clans","https://play-lh.googleusercontent.com/sFmWfYbYp_2ea7VRMTnwd3gjIBrPGXHj_d_ab1_k1q1p2OMk4riGMF1vqxdhONOtTYOt_BVpk7a4AYcKU68LNGQ",4.6f,true),
            Game("Clash Royale","https://img.utdstc.com/icon/3bd/24a/3bd24a94f7a3aaa9b9e02ff15ee37bed57f51e784b1e6b9cdfaf5c0eb4b50c39:200",4.5f,true),
            Game("Subway Surfers","https://img.poki-cdn.com/cdn-cgi/image/q=78,scq=50,width=1200,height=1200,fit=cover,f=png/9e89c8fe71f2e1179437b6b6d7e3a5a1/subway-surfers.png",4.5f,true),
            Game("Call of Duty","https://www.callofduty.com/content/dam/atvi/callofduty/cod-touchui/store/games/bo6/Store_BO6PDP_Hero.webp",4.6f,true),
        )
        val games6 = arrayListOf(
            Game("Call of Duty","https://www.callofduty.com/content/dam/atvi/callofduty/cod-touchui/store/games/bo6/Store_BO6PDP_Hero.webp",4.6f,true),
            Game("Modern Combat","https://webfac-staging.s3.ap-southeast-1.amazonaws.com/product-pages-cms/staging/assets/MC_5_exclusive_content4_HQ_53429fa161.jpg",4.4f,true),

            Game("Hitman Sniper",
                "https://m.media-amazon.com/images/M/MV5BYjA0OTM5ZTgtMjc4OS00ZTlkLWJiMTUtNmU2MWQwNWY4MmE1XkEyXkFqcGc@._V1_.jpg",
                4.4f,
                false),
            Game("Call of Duty","https://www.callofduty.com/content/dam/atvi/callofduty/cod-touchui/store/games/bo6/Store_BO6PDP_Hero.webp",4.6f,true),
        )
        return arrayListOf(
            Category(
    "Recommended for you",
    ArrayList(games1.map { it.copy() })
            ),
            Category(
    "Top Rated Games",
    ArrayList(games2.map { it.copy() })
            ),
            Category(
                "Modern Games",
                ArrayList(games3.map { it.copy() })
            ),
            Category(
    "Casual Games",
    ArrayList(games4.map { it.copy() })
),
            Category(
    "Strategy Games",
    ArrayList(games5.map { it.copy() })
),
            Category(
    "Popular Games",
    ArrayList(games6.map { it.copy() })
),
            Category(
    "Recommended for you",
    ArrayList(games1.map { it.copy() })
),
            Category(
    "Top Rated Games",
    ArrayList(games2.map { it.copy() }))
//,
//            Category(
//    "Casual Games",
//    ArrayList(games4.map { it.copy() })
//),
//            Category(
//    "Strategy Games",
//    ArrayList(games5.map { it.copy() })
//),
//            Category(
//    "Popular Games",
//    ArrayList(games6.map { it.copy() })
//),
//            Category(
//    "Casual Games",
//    ArrayList(games4.map { it.copy() })
//),
//            Category(
//    "Strategy Games",
//    ArrayList(games5.map { it.copy() })
//),
//            Category(
//    "Popular Games",
//    ArrayList(games6.map { it.copy() })
//),
//            Category(
//    "Recommended for you",
//    ArrayList(games1.map { it.copy() })
//),
//            Category(
//    "Top Rated Games",
//    ArrayList(games2.map { it.copy() })
//),
//            Category(
//    "Casual Games",
//    ArrayList(games4.map { it.copy() })
//),
//            Category(
//    "Strategy Games",
//    ArrayList(games5.map { it.copy() })
//),
//            Category(
//    "Popular Games",
//    ArrayList(games6.map { it.copy() })
//),
//            Category(
//    "Casual Games",
//    ArrayList(games4.map { it.copy() })
//),
//            Category(
//    "Strategy Games",
//    ArrayList(games5.map { it.copy() })
//),
//            Category(
//    "Popular Games",
//    ArrayList(games6.map { it.copy() })
//),
//            Category(
//    "Recommended for you",
//    ArrayList(games1.map { it.copy() })
//),
//            Category(
//    "Strategy Games",
//    ArrayList(games5.map { it.copy() })
//),
//            Category(
//    "Popular Games",
//    ArrayList(games6.map { it.copy() })
//),
//            Category(
//    "Recommended for you",
//    ArrayList(games1.map { it.copy() })
//),
//            Category(
//    "Top Rated Games",
//    ArrayList(games2.map { it.copy() })
//),
//            Category(
//    "Casual Games",
//    ArrayList(games4.map { it.copy() })
//),
//            Category(
//    "Strategy Games",
//    ArrayList(games5.map { it.copy() })
//),


            )
    }
}