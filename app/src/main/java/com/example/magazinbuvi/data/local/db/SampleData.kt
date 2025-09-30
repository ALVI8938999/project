package com.example.magazinbuvi.data.local.db

import com.example.magazinbuvi.data.HashUtils
import com.example.magazinbuvi.data.local.entity.ProductEntity
import com.example.magazinbuvi.data.local.entity.UserEntity
import com.example.magazinbuvi.domain.model.HomeBanner

object SampleData {
    private val respectShoesProducts = listOf(
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS32-180875",
            brand = "RESPECT PREMIUM",
            price = 18590.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Casual",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/185/300_300_0/9lxeicva93vdcd7zwk7osawxu0277wzw.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = true
        ),
        ProductEntity(
            name = "Коричневые ботинки челси из натурального велюра | LX019_01VB-BR-V_Respect",
            brand = "Respect",
            price = 13950.0,
            description = "Коричневые ботинки челси из натурального велюра. Верх: натуральный велюр. Подкладка: текстиль. Сезон: демисезон.",
            color = "Коричневый",
            category = "Женская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/26a/300_300_0/15mstcz5bny5kex0r2iozi47qjcbudlq.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = true
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | JG007-030",
            brand = "Baden",
            price = 12950.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/f3a/300_300_0/pihymcfdd07p6fwlm3qqa2l2csesciza.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = true
        ),
        ProductEntity(
            name = "Коричневые ботинки челси из велюра | 38W195-Z51",
            brand = "Respect",
            price = 15950.0,
            description = "Коричневые ботинки челси из велюра. Верх: нат. велюр гидрофобный. Подкладка: текстиль. Сезон: демисезон.",
            color = "Коричневый",
            category = "Женская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/049/300_300_0/vd8dhbl23kyxbhx2ih940i8fmoubrmtw.JPG",
            sizes = listOf(36, 37, 38, 39, 41),
            isFeatured = true
        ),
        ProductEntity(
            name = "Черные ботинки челси из велюра | 38W196-Z51",
            brand = "Respect",
            price = 15950.0,
            description = "Черные ботинки челси из велюра. Верх: натуральный велюр. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/1e4/300_300_0/td9bd2txynaqtfjgud7bg0m8uxykvneu.JPG",
            sizes = listOf(36, 38, 39, 40, 41),
            isFeatured = true
        ),
        ProductEntity(
            name = "Коричневые ботинки из велюра | VS32-192460",
            brand = "RESPECT PREMIUM",
            price = 17590.0,
            description = "Коричневые ботинки из велюра. Верх: нат. велюр гидрофобный. Подкладка: текстиль. Сезон: демисезон.",
            color = "Коричневый",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/2b9/300_300_0/9kqyovplbyxgyf31yer8418noygaq99u.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = true
        ),
        ProductEntity(
            name = "Черные ботинки из кожи | VS32-192498",
            brand = "RESPECT PREMIUM",
            price = 16590.0,
            description = "Черные ботинки из кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/813/300_300_0/7getdzjg304aa9kxwcaorbu5ufxg1n2k.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = true
        ),
        ProductEntity(
            name = "Черные ботинки из кожи | 38W028-Z80",
            brand = "Respect",
            price = 17590.0,
            description = "Черные ботинки из кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/a89/300_300_0/uc217m6dt0p0qhdau0zibgyzf77ud6ti.JPG",
            sizes = listOf(35, 36, 37, 38, 39, 40, 41),
            isFeatured = true
        ),
        ProductEntity(
            name = "Коричневые ботинки из кожи | 38W029-Z80",
            brand = "Respect",
            price = 17590.0,
            description = "Коричневые ботинки из кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Коричневый",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/25a/300_300_0/hsojfj9zw4ysgzd6n2w96gge5ci4egqe.JPG",
            sizes = listOf(35, 36, 37, 38, 39, 40, 41),
            isFeatured = true
        ),
        ProductEntity(
            name = "Черные ботинки челси из кожи | 38W201-Z60",
            brand = "Respect",
            price = 13590.0,
            description = "Черные ботинки челси из кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/2ec/300_300_0/zcowq489q5nu6t902bc11em2bvd3uu02.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = true
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS32-180111",
            brand = "RESPECT PREMIUM",
            price = 14950.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/837/300_300_0/hkw0n26v8c7qambbss7mjrh7g1ofg17v.JPG",
            sizes = listOf(36, 37, 39, 40),
            isFeatured = true
        ),
        ProductEntity(
            name = "Черные ботинки челси из натурального велюра | LX019_01VB-BL-V_Respect",
            brand = "Respect",
            price = 13950.0,
            description = "Черные ботинки челси из натурального велюра. Верх: натуральный велюр. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/eeb/300_300_0/2m81215w9lcqc1qr2vwy9ctz0bz6nfjh.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = true
        ),
        ProductEntity(
            name = "Черные ботинки из кожи | 38W198-Z60",
            brand = "Respect",
            price = 13590.0,
            description = "Черные ботинки из кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/2c9/300_300_0/i2he3cycwsutjio1pc0x61aw0aldgiyy.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные казаки из кожи | VS32-193183",
            brand = "RESPECT PREMIUM",
            price = 16590.0,
            description = "Черные казаки из кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Казаки",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/998/300_300_0/9vv3la24cu89jrghn6tgbe2pxwc6qlnj.JPG",
            sizes = listOf(35, 36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные казаки из кожи | VS32-193186",
            brand = "RESPECT PREMIUM",
            price = 16590.0,
            description = "Черные казаки из кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Казаки",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/341/300_300_0/3a6gcqtaipp9ymv0l5v352j3a3j8wrhq.JPG",
            sizes = listOf(35, 36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из кожи | JM228-010",
            brand = "Respect",
            price = 14950.0,
            description = "Черные ботинки из кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Casual",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/6a6/300_300_0/yhk0bkroltt3413qdj3c3nyak1gntcl1.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из натуральной кожи | AE004_01KB-BL_RESPECT_PREMIUM",
            brand = "RESPECT PREMIUM",
            price = 18590.0,
            description = "Черные ботинки из натуральной кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/bde/300_300_0/msa02ju9cq632p1d0qfpjjpsik38fk7c.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из кожи | 38W186-Z60",
            brand = "Respect",
            price = 16950.0,
            description = "Черные ботинки из кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/b27/300_300_0/wvf5bsn37pmilhaumyd1sds5fte9uvg5.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS42-166823",
            brand = "RESPECT PREMIUM",
            price = 16590.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Мужская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/98d/300_300_0/agcljw3mg384euofu17nbzub99h8m38u.JPG",
            sizes = listOf(39, 40, 41, 42, 43, 44, 45, 46),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS42-183573",
            brand = "Respect",
            price = 13590.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Мужская обувь",
            subCategory = "Ботинки — Комфортные",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/9d3/300_300_0/owg121s4t73h1pqk6o3oeue5nqeehw83.JPG",
            sizes = listOf(39, 40, 41, 42, 43, 44, 45),
            isFeatured = false
        ),
        ProductEntity(
            name = "Коричневые ботинки челси из гладкой кожи | VS42-167209",
            brand = "RESPECT PREMIUM",
            price = 17950.0,
            description = "Коричневые ботинки челси из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Оранжевый",
            category = "Мужская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/39a/300_300_0/kox84riigc9osn77ct87rm85fz4smzkj.JPG",
            sizes = listOf(39, 40, 41, 42, 43, 44, 45, 46),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные зимние ботинки из гладкой кожи | VS12-180072",
            brand = "RESPECT PREMIUM",
            price = 18950.0,
            description = "Черные зимние ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: натуральный мех. Сезон: зима.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/01c/300_300_0/exexhztvy11gfgk67r45f04qen2u1cr2.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные зимние ботинки из гладкой кожи | HV087_01_01_SH (Respect)",
            brand = "Respect",
            price = 8950.0,
            description = "Черные зимние ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: натуральная шерсть. Сезон: зима.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Casual",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/f05/300_300_0/mtphnrxislees2rlha980c4hvctibqcr.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные зимние ботинки из кожи | U528-060",
            brand = "Baden",
            price = 14950.0,
            description = "Черные зимние ботинки из кожи. Верх: натуральная кожа. Подкладка: натуральная шерсть. Сезон: зима.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Casual",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/796/300_300_0/e6o6dc74b6hf3bpmoq8aukx17ekdbxvz.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Зимние ботинки из нубука цвета хаки | VK22-184736",
            brand = "Respect",
            price = 11950.0,
            description = "Зимние ботинки из нубука цвета хаки. Верх: натуральный нубук. Подкладка: натуральная шерсть. Сезон: зима.",
            color = "Хаки",
            category = "Мужская обувь",
            subCategory = "Ботинки — Sport",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/755/300_300_0/td2t1zpobvwwsl2iobk1vg7mw0gc7d5n.JPG",
            sizes = listOf(39, 40, 41, 42, 44, 45),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS32-183961",
            brand = "Respect",
            price = 12590.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/2fe/300_300_0/tbqricamoex4fp3x926sddhkyrk0w4hj.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки челси из гладкой кожи | VS32-165271",
            brand = "Respect",
            price = 14950.0,
            description = "Черные ботинки челси из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/612/300_300_0/t1ig6rh7qxi9ogga4o5nay7ga70mww3u.JPG",
            sizes = listOf(36, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS32-184330",
            brand = "Respect",
            price = 12590.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/62b/300_300_0/zox6ksrv4it9qp6x1mdc17dd76xye0kn.JPG",
            sizes = listOf(37, 40),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные зимние челси из натурального велюра | VK12-132458",
            brand = "Respect",
            price = 11990.0,
            description = "Черные зимние челси из натурального велюра. Верх: натуральный велюр. Подкладка: натуральная шерсть. Сезон: зима.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/aa0/300_300_0/4a9cskwq2y5ip110zlw7dv6donjsp0yt.JPG",
            sizes = listOf(37, 39, 40),
            isFeatured = false
        ),
        ProductEntity(
            name = "Коричневые зимние ботинки из натурального велюра | VS11-180334",
            brand = "RESPECT PREMIUM",
            price = 16390.0,
            description = "Коричневые зимние ботинки из натурального велюра. Верх: натуральный велюр. Подкладка: натуральный мех. Сезон: зима.",
            color = "Коричневый",
            category = "Женская обувь",
            subCategory = "Ботинки — Casual",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/005/300_300_0/gb8g2380ir1b888pdevn7maqkf9w0cc9.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = false
        ),
        ProductEntity(
            name = "Зеленые зимние челси из натурального велюра | VK12-132457",
            brand = "Respect",
            price = 11990.0,
            description = "Зеленые зимние челси из натурального велюра. Верх: натуральный велюр. Подкладка: натуральная шерсть. Сезон: зима.",
            color = "Зеленый",
            category = "Женская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/73b/300_300_0/k0vvp45iil0p9r7po4noy4p2u9se5d4d.JPG",
            sizes = listOf(37, 38, 39, 40),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные зимние ботинки из натурального велюра | VK12-182170",
            brand = "Respect",
            price = 14590.0,
            description = "Черные зимние ботинки из натурального велюра. Верх: натуральный велюр. Подкладка: натуральная шерсть. Сезон: зима.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/6b0/300_300_0/vtacr8ks2yvfqmp3tvl6he1ed5mzk7n3.JPG",
            sizes = listOf(36, 37, 38, 39),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные зимние ботинки из кожи | VK22-184359",
            brand = "Respect",
            price = 12950.0,
            description = "Черные зимние ботинки из кожи. Верх: натуральная кожа. Подкладка: натуральная шерсть. Сезон: зима.",
            color = "Черный",
            category = "Мужская обувь",
            subCategory = "Ботинки — Casual",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/940/300_300_0/5qrxvmhtkxlj860ya6s07t34b33je0nj.JPG",
            sizes = listOf(40, 41, 42, 43, 45),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS72-192079",
            brand = "Respect",
            price = 13950.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Челси",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/6de/300_300_0/ey8sfwcp6tx9aqafpx6s4ydogg9ui4nb.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS72-192078",
            brand = "Respect",
            price = 13950.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/82b/300_300_0/d7aah1vteol95v5y3koigtdnjze2kmwi.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | XR1265-8A2011-XP313",
            brand = "Respect",
            price = 12590.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Casual",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/99b/300_300_0/1wgkeocxphbe5j3twpupytz8ejv8a599.JPG",
            sizes = listOf(36, 37, 38, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Коричневые ботинки из гладкой кожи | VS72-192080",
            brand = "Respect",
            price = 13590.0,
            description = "Коричневые ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Коричневый",
            category = "Женская обувь",
            subCategory = "Ботинки — Casual",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/e38/300_300_0/pkfg2yxbkwqvpgzw0oi3jcpud5vozxuw.JPG",
            sizes = listOf(36, 37, 38, 39, 40, 41),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | XN007_03KB-BL-V_RESPECT_PREMIUM",
            brand = "RESPECT PREMIUM",
            price = 16950.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Casual",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/589/300_300_0/gbllt7a0xhn2vccw68qtgu9syxmzy6qt.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS32-180070",
            brand = "Respect",
            price = 13950.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/9bd/300_300_0/5iqf9j5n5dnkdwm5ijnwe1aics9f0fq0.JPG",
            sizes = listOf(36, 37, 38, 39, 40),
            isFeatured = false
        ),
        ProductEntity(
            name = "Черные ботинки из гладкой кожи | VS32-180101",
            brand = "Respect",
            price = 15590.0,
            description = "Черные ботинки из гладкой кожи. Верх: натуральная кожа. Подкладка: текстиль. Сезон: демисезон.",
            color = "Черный",
            category = "Женская обувь",
            subCategory = "Ботинки — Классические",
            imageUrl = "https://respect-shoes.ru/upload/resize_cache/iblock/ad2/300_300_0/ge465dwzpv0311srt95xjc1d493kizdd.JPG",
            sizes = listOf(35, 36, 37, 38, 39, 40),
            isFeatured = false
        )
    )

    fun products(): List<ProductEntity> = respectShoesProducts

    fun banners(): List<HomeBanner> = listOf(
        HomeBanner(
            id = "respect-new-season",
            title = "Новая коллекция Respect",
            subtitle = "Выбор зимних ботинок и челси с натуральным мехом",
            imageUrl = "https://respect-shoes.ru/upload/mindbox/f3f/f3f206cca08f54b09fda12821d005f48.jpg",
            background = "#171725",
            cta = "Смотреть каталог",
            link = "https://respect-shoes.ru/catalog/zhenshchinam/botinki/"
        ),
        HomeBanner(
            id = "respect-premium",
            title = "Respect Premium",
            subtitle = "Ручная выделка кожи и надежная защита от влаги",
            imageUrl = "https://respect-shoes.ru/upload/mindbox/0d6/0d64a28d6ffe2a80ba8a4182de5014f4.jpg",
            background = "#0C1A24",
            cta = "Выбрать пару",
            link = "https://respect-shoes.ru/brand/respect-premium/"
        ),
        HomeBanner(
            id = "respect-sale",
            title = "-30% на вторую пару",
            subtitle = "Акция действует на модели для всей семьи",
            imageUrl = "https://respect-shoes.ru/upload/mindbox/91f/91f88f653c2ac989bd5f3cc7959b2fd0.jpg",
            background = "#401729",
            cta = "Условия акции",
            link = "https://respect-shoes.ru/actions/"
        )
    )

    fun defaultUsers(): List<UserEntity> = listOf(
        UserEntity(
            id = 0,
            name = "Администратор Respect",
            email = "admin@respectshop.ru",
            phone = "+7 900 000-00-00",
            passwordHash = HashUtils.hash("admin123"),
            address = "Москва, ул. Тверская, 1",
            isAdmin = true
        ),
        UserEntity(
            id = 0,
            name = "Мария Иванова",
            email = "maria@example.com",
            phone = "+7 921 300-20-20",
            passwordHash = HashUtils.hash("password"),
            address = "Санкт-Петербург, Невский проспект, 40",
            isAdmin = false
        )
    )
}
