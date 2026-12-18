package com.animalcards.app.data

import com.animalcards.app.model.Animal
import com.animalcards.app.model.AnimalCategory
import com.animalcards.app.model.AnimalCategory.COMMON
import com.animalcards.app.model.AnimalCategory.DAILY_ITEMS
import com.animalcards.app.model.AnimalCategory.DINOSAURS
import com.animalcards.app.model.AnimalCategory.FRUITS
import com.animalcards.app.model.AnimalCategory.LAND
import com.animalcards.app.model.AnimalCategory.NATURE_SPACE
import com.animalcards.app.model.AnimalCategory.OCEAN
import com.animalcards.app.model.AnimalCategory.SKY
import com.animalcards.app.model.AnimalCategory.VEGETABLES
import com.animalcards.app.model.AnimalCategory.VEHICLES

object AnimalRepository {

    val animals: List<Animal> = listOf(
        Animal(
            "panda", "大熊猫", "dà xióng māo", "Giant Panda", "森林", 0xFF4CAF50, 0xFFEAF7EC, null, setOf(COMMON, LAND),
            "大熊猫最爱吃新鲜竹子，每天要花十几个小时慢慢吃呢！"
        ),
        Animal(
            "lion", "狮子", "shī zi", "Lion", "草原", 0xFFFF9800, 0xFFFFF4E0, "lion.ogg", setOf(COMMON, LAND),
            "雄狮子脖子周围有一圈威风的鬃毛，它的吼声能传好几公里远！"
        ),
        Animal(
            "tiger", "老虎", "lǎo hǔ", "Tiger", "森林", 0xFFFF7043, 0xFFFFEDE6, "tiger.wav", setOf(COMMON, LAND),
            "每只老虎身上的条纹都独一无二，而且它们居然很喜欢游泳哦！"
        ),
        Animal(
            "elephant", "大象", "dà xiàng", "Elephant", "草原", 0xFF5C6BC0, 0xFFECEFFA, "elephant.ogg", setOf(COMMON, LAND),
            "大象是陆地上最大的动物，长长的鼻子既能吸水喝，又能摘树叶！"
        ),
        Animal(
            "giraffe", "长颈鹿", "cháng jǐng lù", "Giraffe", "草原", 0xFFF9A825, 0xFFFFF8E1, "giraffe.ogg", setOf(COMMON, LAND),
            "长颈鹿是世界上最高的陆地动物，紫黑色的舌头足足有半米长！"
        ),
        Animal(
            "zebra", "斑马", "bān mǎ", "Zebra", "草原", 0xFF546E7A, 0xFFECEFF1, "zebra.ogg", setOf(LAND),
            "斑马黑白相间的条纹就像指纹一样，奔跑时能让天敌眼花缭乱！"
        ),
        Animal(
            "monkey", "猴子", "hóu zi", "Monkey", "森林", 0xFF8D6E63, 0xFFF5EFEA, "monkey.ogg", setOf(COMMON, LAND),
            "猴子非常聪明灵活，长长的尾巴能帮它们在树枝间保持平衡！"
        ),
        Animal(
            "koala", "考拉", "kǎo lā", "Koala", "森林", 0xFF78909C, 0xFFEDF2F4, null, setOf(LAND),
            "考拉每天要睡将近二十个小时，醒来就抱着桉树吃嫩叶子！"
        ),
        Animal(
            "kangaroo", "袋鼠", "dài shǔ", "Kangaroo", "草原", 0xFFD88342, 0xFFFDF0E5, null, setOf(LAND),
            "袋鼠妈妈肚子上有个温暖的育儿袋，宝宝小时候就住在里面！"
        ),
        Animal(
            "fox", "狐狸", "hú li", "Fox", "森林", 0xFFFF6D3B, 0xFFFFECE5, "fox.mp3", setOf(LAND),
            "狐狸的大尾巴毛茸茸的，冬天睡觉时可以当成暖和的小被子！"
        ),
        Animal(
            "wolf", "狼", "láng", "Wolf", "森林", 0xFF607D8B, 0xFFECF1F4, "wolf.ogg", setOf(LAND),
            "狼喜欢成群结队一起生活，它们会用长长的嚎叫声和同伴聊天！"
        ),
        Animal(
            "bear", "棕熊", "zōng xióng", "Brown Bear", "森林", 0xFF795548, 0xFFF4ECE8, "bear.ogg", setOf(LAND),
            "棕熊最爱吃蜂蜜和河里的大马哈鱼，冬天还会躲进树洞冬眠哦！"
        ),
        Animal(
            "polar_bear", "北极熊", "běi jí xióng", "Polar Bear", "极地", 0xFF29B6F6, 0xFFE6F6FE, "polar_bear.ogg", setOf(LAND),
            "北极熊的毛其实是透明中空的，下面的皮肤还是黑色的，超级保暖！"
        ),
        Animal(
            "rabbit", "兔子", "tù zi", "Rabbit", "田野", 0xFFEC407A, 0xFFFDEBF2, null, setOf(COMMON, LAND),
            "兔子的长耳朵不仅听觉灵敏，夏天还能帮它把身体热量散出去！"
        ),
        Animal(
            "cat", "小猫", "xiǎo māo", "Cat", "家园", 0xFFFFA726, 0xFFFFF3E0, "cat.ogg", setOf(COMMON, LAND),
            "小猫走路悄悄的没有声音，开心的时候喉咙里还会发出呼噜呼噜声！"
        ),
        Animal(
            "dog", "小狗", "xiǎo gǒu", "Dog", "家园", 0xFFAB7E52, 0xFFF7F0E8, "dog.ogg", setOf(COMMON, LAND),
            "小狗的鼻子超级灵敏，开心见到好朋友时会不停地摇尾巴！"
        ),
        Animal(
            "pig", "小猪", "xiǎo zhū", "Pig", "农场", 0xFFF06292, 0xFFFCEAF0, "pig.ogg", setOf(COMMON, LAND),
            "小猪其实非常聪明爱干净，滚泥巴是为了给身体降温防晒哦！"
        ),
        Animal(
            "cow", "奶牛", "nǎi niú", "Cow", "农场", 0xFF66BB6A, 0xFFEDF7EE, "cow.ogg", setOf(COMMON, LAND),
            "奶牛有四个胃室，吃下去的青草会慢慢嚼细，产出香甜的牛奶！"
        ),
        Animal(
            "sheep", "绵羊", "mián yáng", "Sheep", "农场", 0xFF81C784, 0xFFEEF7EE, "sheep.ogg", setOf(COMMON, LAND),
            "绵羊身上的卷毛暖暖软软的，剪下来可以织成漂亮的毛衣！"
        ),
        Animal(
            "horse", "马", "mǎ", "Horse", "草原", 0xFFA16B47, 0xFFF6EFE9, "horse.ogg", setOf(COMMON, LAND),
            "马儿奔跑速度非常快，神奇的是它们站着也能安心打盹睡觉！"
        ),
        Animal(
            "deer", "梅花鹿", "méi huā lù", "Sika Deer", "森林", 0xFFCA8A4B, 0xFFFAF2E8, "deer.ogg", setOf(LAND),
            "梅花鹿身上点缀着像梅花一样的白斑点，走起路来优雅又轻盈！"
        ),
        Animal(
            "hedgehog", "刺猬", "cì wei", "Hedgehog", "森林", 0xFF8D6E63, 0xFFF4EEEB, null, setOf(LAND),
            "刺猬遇到危险时会把身体缩成一个圆滚滚的小刺球来保护自己！"
        ),
        Animal(
            "penguin", "企鹅", "qǐ é", "Penguin", "极地", 0xFF42A5F5, 0xFFE8F4FE, "penguin.ogg", setOf(COMMON, OCEAN),
            "企鹅虽然是鸟类不会飞，但在冰冷的海水里却是超级厉害的游泳健将！"
        ),
        Animal(
            "owl", "猫头鹰", "māo tóu yīng", "Owl", "天空", 0xFF7E57C2, 0xFFF1ECFA, "owl.mp3", setOf(SKY),
            "猫头鹰白天睡觉晚上抓老鼠，它的脖子可以转好大一个圈哦！"
        ),
        Animal(
            "eagle", "老鹰", "lǎo yīng", "Eagle", "天空", 0xFF5D4037, 0xFFF3ECE9, "eagle.ogg", setOf(SKY),
            "老鹰的视力像望远镜一样厉害，飞在高空也能看清地面上的小猎物！"
        ),
        Animal(
            "peacock", "孔雀", "kǒng què", "Peacock", "天空", 0xFF26A69A, 0xFFE6F6F4, "peacock.ogg", setOf(SKY),
            "雄孔雀展开尾巴时就像一把五彩斑斓的大扇子，美丽极了！"
        ),
        Animal(
            "flamingo", "火烈鸟", "huǒ liè niǎo", "Flamingo", "湿地", 0xFFFF5C8D, 0xFFFFEAF1, "flamingo.ogg", setOf(SKY),
            "火烈鸟喜欢金鸡独立单脚站立，粉红色的羽毛和爱吃的食物有关呢！"
        ),
        Animal(
            "dolphin", "海豚", "hǎi tún", "Dolphin", "海洋", 0xFF039BE5, 0xFFE3F5FD, "dolphin.wav", setOf(COMMON, OCEAN),
            "海豚非常聪明友好，睡觉时左右半脑还会轮流休息保持清醒！"
        ),
        Animal(
            "whale", "鲸鱼", "jīng yú", "Whale", "海洋", 0xFF1E88E5, 0xFFE6F2FD, "whale.ogg", setOf(OCEAN),
            "鲸鱼是海洋里的巨无霸，它们会浮出水面呼吸，还会唱悠扬的鲸歌！"
        ),
        Animal(
            "shark", "鲨鱼", "shā yú", "Shark", "海洋", 0xFF3949AB, 0xFFE9ECF8, null, setOf(OCEAN),
            "鲨鱼一生中会不断长出新牙齿，游动时几乎不会发出一点声音！"
        ),
        Animal(
            "turtle", "海龟", "hǎi guī", "Sea Turtle", "海洋", 0xFF2E7D32, 0xFFE8F5E9, null, setOf(OCEAN),
            "海龟背着坚硬的大壳，能在大海里游几千公里，而且非常长寿哦！"
        ),
        Animal(
            "frog", "青蛙", "qīng wā", "Frog", "湿地", 0xFF43A047, 0xFFEAF6EB, "frog.ogg", setOf(COMMON, LAND),
            "青蛙小时候是圆圆的小蝌蚪，长大后是捕捉害虫的田间小卫士！"
        ),
        Animal(
            "donkey", "毛驴", "máo lǘ", "Donkey", "农场", 0xFF795548, 0xFFF4ECE8, null, setOf(COMMON, LAND),
            "毛驴的两只长耳朵能分别转动，一只听前面，一只听后面！"
        ),
        Animal(
            "camel", "骆驼", "luò tuo", "Camel", "沙漠", 0xFFD88342, 0xFFFDF0E5, "camel.wav", setOf(LAND),
            "骆驼的驼峰里存着脂肪，找不到食物时就靠它补充能量！"
        ),
        Animal(
            "rhinoceros", "犀牛", "xī niú", "Rhinoceros", "草原", 0xFF607D8B, 0xFFECF1F4, null, setOf(LAND),
            "犀牛鼻子上的角和我们的指甲一样，主要由角蛋白组成！"
        ),
        Animal(
            "hippopotamus", "河马", "hé mǎ", "Hippopotamus", "湿地", 0xFF8064AC, 0xFFF1ECFA, null, setOf(LAND),
            "河马的眼睛、耳朵和鼻孔都长得很靠上，泡在水里也能看、能听、能呼吸！"
        ),
        Animal(
            "duck", "鸭子", "yā zi", "Duck", "湿地", 0xFF00897B, 0xFFE6F6F4, "duck.ogg", setOf(COMMON, SKY),
            "鸭子的脚趾之间连着一层蹼，向后一划，身体就往前游！"
        ),
        Animal(
            "swan", "天鹅", "tiān é", "Swan", "湿地", 0xFF42A5F5, 0xFFE8F4FE, "swan.ogg", setOf(SKY),
            "天鹅把长脖子伸进水里吃水草，有时还会把尾巴高高翘起来！"
        ),
        Animal(
            "parrot", "鹦鹉", "yīng wǔ", "Parrot", "森林", 0xFFE64A19, 0xFFFFEDE6, "parrot.ogg", setOf(COMMON, SKY),
            "鹦鹉每只脚有两根脚趾朝前、两根朝后，能像小手一样抓住树枝！"
        ),
        Animal(
            "octopus", "章鱼", "zhāng yú", "Octopus", "海洋", 0xFFEC407A, 0xFFFDEBF2, null, setOf(COMMON, OCEAN),
            "章鱼有八条腕，腕上的小吸盘既能抓住食物，还能尝出味道！"
        ),
        Animal(
            "seal", "海豹", "hǎi bào", "Seal", "海洋", 0xFF546E7A, 0xFFECEFF1, "seal.ogg", setOf(OCEAN),
            "小鱼游过会留下水波，海豹用敏感的胡须就能察觉到！"
        ),
        Animal(
            "crab", "螃蟹", "páng xie", "Crab", "海滩", 0xFFF4511E, 0xFFFFECE5, null, setOf(COMMON, OCEAN),
            "螃蟹长大时会脱下旧壳，等新壳慢慢变硬，就又有了合身的盔甲！"
        ),
        Animal(
            "rooster", "公鸡", "gōng jī", "Rooster", "农场", 0xFFE53935, 0xFFFDEAEA, "rooster.ogg", setOf(COMMON, LAND),
            "大公鸡头顶红红的鸡冠，每天清晨都会喔喔打鸣叫大家起床！"
        ),
        Animal(
            "crocodile", "鳄鱼", "è yú", "Crocodile", "河流", 0xFF2E7D32, 0xFFE8F5E9, "crocodile.ogg", setOf(COMMON, LAND),
            "鳄鱼是古老的爬行动物，只把眼睛和鼻孔露出水面就能悄悄观察四周！"
        ),
        Animal(
            "squirrel", "松鼠", "sōng shǔ", "Squirrel", "森林", 0xFFD87A3C, 0xFFFCF0E6, "squirrel.ogg", setOf(COMMON, LAND),
            "小松鼠最爱在秋天藏松果和坚果，毛茸茸的大尾巴还能当降落伞！"
        ),
        Animal(
            "dove", "鸽子", "gē zi", "Dove", "天空", 0xFF78909C, 0xFFEDF2F4, "dove.ogg", setOf(COMMON, SKY),
            "鸽子有着神奇的认路本领，不管飞到多远都能准确找到回家的路！"
        ),
        Animal(
            "butterfly", "蝴蝶", "hú dié", "Butterfly", "天空", 0xFFEC407A, 0xFFFDEBF2, null, setOf(COMMON, SKY),
            "漂亮的蝴蝶小时候是毛毛虫，破茧而出后就会在花丛间翩翩起舞！"
        ),
        Animal(
            "bee", "蜜蜂", "mì fēng", "Honeybee", "天空", 0xFFFFA000, 0xFFFFF5E0, "bee.ogg", setOf(COMMON, SKY),
            "勤劳的小蜜蜂每天采花蜜酿蜂蜜，还会跳八字舞告诉同伴花在哪！"
        ),
        Animal(
            "jellyfish", "水母", "shuǐ mǔ", "Jellyfish", "海洋", 0xFFEC407A, 0xFFFDECF2, null, setOf(OCEAN),
            "水母像一把半透明的小雨伞，在深海里一伸一缩漂浮着，美丽极了！"
        ),
        Animal(
            "lobster", "龙虾", "lóng xiā", "Lobster", "海洋", 0xFFD84315, 0xFFFCEBE6, null, setOf(OCEAN),
            "龙虾披着坚硬的大红盔甲，头顶有两根长长的触须用来探路！"
        ),
        Animal(
            "clownfish", "小丑鱼", "xiǎo chǒu yú", "Clownfish", "海洋", 0xFFFF7043, 0xFFFFEEE7, null, setOf(COMMON, OCEAN),
            "小丑鱼穿着橙白条纹的花衣服，最喜欢和海葵做好朋友住在一起！"
        ),
        // 工程车分类 (12种)
        Animal(
            "excavator", "挖掘机", "wā jué jī", "Excavator", "工地", 0xFFF9A825, 0xFFFFF8E1, null, setOf(VEHICLES),
            "挖掘机有长长的机械臂和大铲斗，能轻松挖出又深又大的土坑！"
        ),
        Animal(
            "bulldozer", "推土机", "tuī tǔ jī", "Bulldozer", "工地", 0xFFFF9800, 0xFFFFF3E0, null, setOf(VEHICLES),
            "推土机前面装着一块大铁板，力气超大，能把成堆的泥土推得平平整整！"
        ),
        Animal(
            "crane", "吊车", "diào chē", "Crane", "工地", 0xFFF57C00, 0xFFFFF0E0, null, setOf(VEHICLES),
            "吊车能伸出高高的大长臂，用大铁钩把重重的建筑材料吊到高楼上！"
        ),
        Animal(
            "mixer_truck", "搅拌车", "jiǎo bàn chē", "Concrete Mixer", "工地", 0xFFFF7043, 0xFFFFECE6, null, setOf(VEHICLES),
            "搅拌车背着一个不停旋转的大滚筒，能让里面的水泥一直保持软软的不变硬！"
        ),
        Animal(
            "dump_truck", "翻斗车", "fān dǒu chē", "Dump Truck", "工地", 0xFFFB8C00, 0xFFFFF2E0, null, setOf(VEHICLES),
            "翻斗车后面的大车厢可以高高抬起，哗啦一下就把沙子和石头全倒出来！"
        ),
        Animal(
            "road_roller", "压路机", "yā lù jī", "Road Roller", "工地", 0xFFFBC02D, 0xFFFFF9E2, null, setOf(VEHICLES),
            "压路机前面有一个超级重的大铁轮子，能把坑坑洼洼的路面压得平平的！"
        ),
        Animal(
            "forklift", "叉车", "chā chē", "Forklift", "仓库", 0xFFFF6D00, 0xFFFFEFE0, null, setOf(VEHICLES),
            "叉车前面有两根结实的大叉子，能轻松把沉重的货箱举高高搬运！"
        ),
        Animal(
            "tractor", "拖拉机", "tuō lā jī", "Tractor", "农场", 0xFF43A047, 0xFFEAF6EB, null, setOf(VEHICLES),
            "拖拉机的大轮胎花纹特别深，在松软的泥地里也能稳稳地耕田拉货！"
        ),
        Animal(
            "fire_engine", "消防车", "xiāo fáng chē", "Fire Engine", "救援", 0xFFE53935, 0xFFFDEAEA, null, setOf(VEHICLES),
            "红色的消防车装着长长的云梯和高压水枪，是最勇敢的灭火大英雄！"
        ),
        Animal(
            "ambulance", "救护车", "jiù hù chē", "Ambulance", "救援", 0xFFEF5350, 0xFFFEECEC, null, setOf(VEHICLES),
            "救护车闪着警灯呜哇呜哇飞驰，能第一时间把生病或受伤的人送去医院！"
        ),
        Animal(
            "police_car", "警车", "jǐng chē", "Police Car", "巡逻", 0xFF1E88E5, 0xFFE6F2FD, null, setOf(VEHICLES),
            "警车车顶亮着红蓝警灯，警察叔叔开着它日夜巡逻保护大家的安全！"
        ),
        Animal(
            "garbage_truck", "垃圾车", "lā jī chē", "Garbage Truck", "环卫", 0xFF2E7D32, 0xFFE8F5E9, null, setOf(VEHICLES),
            "绿色的垃圾车每天把城市里的垃圾收走，是让街道变干净的小能手！"
        ),
        // 常见交通工具与特种车辆 (11种)
        Animal(
            "car", "小轿车", "xiǎo jiào chē", "Car", "出行", 0xFF1E88E5, 0xFFE6F2FD, null, setOf(VEHICLES),
            "小轿车有四个轮子、舒适的座椅和方向盘，是爸爸妈妈带我们出门的好帮手！"
        ),
        Animal(
            "bus", "公交车", "gōng jiāo chē", "Bus", "出行", 0xFF43A047, 0xFFEAF6EB, null, setOf(VEHICLES),
            "大大的公交车里有很多座位，每天沿着固定路线把大家安全送到目的地！"
        ),
        Animal(
            "taxi", "出租车", "chū zū chē", "Taxi", "出行", 0xFFF9A825, 0xFFFFF8E1, null, setOf(VEHICLES),
            "出租车车顶亮着专属小灯箱，招招手就能停下来把我们送到想去的地方！"
        ),
        Animal(
            "truck", "货车", "huò chē", "Truck", "货运", 0xFF5C6BC0, 0xFFECEFFA, null, setOf(VEHICLES),
            "大货车有着宽宽的车厢和强劲的发动机，能把水果、玩具和物资运往全国各地！"
        ),
        Animal(
            "motorcycle", "摩托车", "mó tuō chē", "Motorcycle", "出行", 0xFFE53935, 0xFFFDEAEA, null, setOf(VEHICLES),
            "摩托车只有两个轮子却跑得很快，骑摩托车一定要戴好安全头盔哦！"
        ),
        Animal(
            "e_scooter", "电动车", "diàn dòng chē", "Electric Scooter", "出行", 0xFF00ACC1, 0xFFE4F7FA, null, setOf(VEHICLES),
            "两轮电动车用电驱动，骑起来安静又环保，是中国街头最常见的代步车！"
        ),
        Animal(
            "bicycle", "自行车", "zì xíng chē", "Bicycle", "出行", 0xFF26A69A, 0xFFE6F6F4, null, setOf(VEHICLES),
            "自行车不用加油也不用充电，靠双脚踩踏板就能往前跑，还能锻炼身体呢！"
        ),
        Animal(
            "tank", "坦克", "tǎn kè", "Tank", "军事", 0xFF558B2F, 0xFFEDF5E6, null, setOf(VEHICLES),
            "坦克披着厚厚的钢铁装甲，脚下踩着结实的履带，泥地山坡都能稳稳开过去！"
        ),
        Animal(
            "train", "火车", "huǒ chē", "Train", "铁路", 0xFF2E7D32, 0xFFE8F5E9, null, setOf(VEHICLES),
            "长长的火车由火车头拉着好多节车厢，沿着铁轨哐当哐当驶向远方！"
        ),
        Animal(
            "high_speed_rail", "高铁", "gāo tiě", "High-Speed Train", "铁路", 0xFFD84315, 0xFFFCEBE6, null, setOf(VEHICLES),
            "中国复兴号高铁有着流线型的子弹车头，跑得飞快又超级平稳，硬币都能立在窗台上！"
        ),
        Animal(
            "subway", "地铁", "dì tiě", "Subway", "轨道", 0xFF039BE5, 0xFFE3F5FD, null, setOf(VEHICLES),
            "地铁像一条快速的地下巨龙，在城市地底的隧道里穿梭，从来不会堵车哦！"
        ),
        // 常见水果 (15种)
        Animal(
            "apple", "苹果", "píng guǒ", "Apple", "水果", 0xFFE53935, 0xFFFDEAEA, null, setOf(FRUITS),
            "红彤彤的苹果脆脆甜甜的，每天吃一个苹果能让身体更有活力！"
        ),
        Animal(
            "banana", "香蕉", "xiāng jiāo", "Banana", "水果", 0xFFF9A825, 0xFFFFF8E1, null, setOf(FRUITS),
            "黄澄澄的香蕉弯弯的像月亮，剥开果皮软糯香甜，小猴子也最爱吃！"
        ),
        Animal(
            "watermelon", "西瓜", "xī guā", "Watermelon", "水果", 0xFF43A047, 0xFFEAF6EB, null, setOf(FRUITS),
            "大西瓜穿着绿条纹外衣，里面是红红的果肉和满满的甘甜水分，夏天吃最解渴！"
        ),
        Animal(
            "strawberry", "草莓", "cǎo méi", "Strawberry", "水果", 0xFFEC407A, 0xFFFDEBF2, null, setOf(FRUITS),
            "草莓像一颗红红的小爱心，神奇的是它的小籽长在果皮外面哦！"
        ),
        Animal(
            "grape", "葡萄", "pú tao", "Grapes", "水果", 0xFF8E24AA, 0xFFF4E9F8, null, setOf(FRUITS),
            "葡萄一串串圆滚滚的像紫水晶，咬一口酸酸甜甜满嘴果汁！"
        ),
        Animal(
            "orange", "橙子", "chéng zi", "Orange", "水果", 0xFFFF9800, 0xFFFFF3E0, null, setOf(FRUITS),
            "圆圆的橙子散发着清香，富含维生素 C，剥开里面是一瓣一瓣的果肉！"
        ),
        Animal(
            "peach", "桃子", "táo zi", "Peach", "水果", 0xFFFF7043, 0xFFFFEDE6, null, setOf(FRUITS),
            "粉嫩嫩的水蜜桃表面有一层软软的小绒毛，咬下去香甜多汁！"
        ),
        Animal(
            "pear", "梨", "lí", "Pear", "水果", 0xFF9CCC65, 0xFFF2F8EA, null, setOf(FRUITS),
            "脆生生的梨子水分超级多，秋天吃梨还能帮嗓子润润的！"
        ),
        Animal(
            "cherry", "樱桃", "yīng táo", "Cherry", "水果", 0xFFD81B60, 0xFFFCE8F0, null, setOf(FRUITS),
            "红宝石一样的小樱桃圆润发亮，常常两颗连着细细的果柄长在一起！"
        ),
        Animal(
            "pineapple", "菠萝", "bō luó", "Pineapple", "水果", 0xFFFBC02D, 0xFFFFF9E2, null, setOf(FRUITS),
            "菠萝头顶戴着一顶绿色的尖尖王冠，黄色的果肉酸甜又清香！"
        ),
        Animal(
            "mango", "芒果", "máng guǒ", "Mango", "水果", 0xFFFFA000, 0xFFFFF4E0, null, setOf(FRUITS),
            "金黄色的芒果香气扑鼻，果肉滑嫩香甜，里面藏着一块扁扁的大果核！"
        ),
        Animal(
            "kiwi", "猕猴桃", "mí hóu táo", "Kiwi", "水果", 0xFF689F38, 0xFFEEF6E8, null, setOf(FRUITS),
            "猕猴桃外面毛茸茸的，切开里面却是翠绿色的果肉和一圈黑色小籽！"
        ),
        Animal(
            "lemon", "柠檬", "níng méng", "Lemon", "水果", 0xFFFDD835, 0xFFFFFBE3, null, setOf(FRUITS),
            "黄澄澄的柠檬闻起来特别清新，味道超级酸，泡蜂蜜柠檬水超好喝！"
        ),
        Animal(
            "blueberry", "蓝莓", "lán méi", "Blueberry", "水果", 0xFF3949AB, 0xFFE9ECF8, null, setOf(FRUITS),
            "蓝莓像一颗颗深蓝色的小珍珠，酸甜可口，对保护小眼睛很有帮助哦！"
        ),
        Animal(
            "coconut", "椰子", "yē zi", "Coconut", "水果", 0xFF8D6E63, 0xFFF5EFEA, null, setOf(FRUITS),
            "长在高高椰子树上的大椰子壳很硬，插上吸管就能喝到清甜的椰子水！"
        ),
        // 常见蔬菜 (15种)
        Animal(
            "tomato", "西红柿", "xī hóng shì", "Tomato", "蔬菜", 0xFFE53935, 0xFFFDEAEA, null, setOf(VEGETABLES),
            "红彤彤的西红柿又叫番茄，生吃酸甜多汁，炒鸡蛋更是香喷喷！"
        ),
        Animal(
            "carrot", "胡萝卜", "hú luó bo", "Carrot", "蔬菜", 0xFFFF7043, 0xFFFFEDE6, null, setOf(VEGETABLES),
            "橙色的胡萝卜长在泥土里，脆脆甜甜的，是小白兔最爱吃的营养蔬菜！"
        ),
        Animal(
            "broccoli", "西兰花", "xī lán huā", "Broccoli", "蔬菜", 0xFF2E7D32, 0xFFE8F5E9, null, setOf(VEGETABLES),
            "绿油油的西兰花长得像一棵迷你小树，营养超级丰富，吃了身体棒棒的！"
        ),
        Animal(
            "corn", "玉米", "yù mǐ", "Corn", "蔬菜", 0xFFF9A825, 0xFFFFF8E1, null, setOf(VEGETABLES),
            "剥开绿色的玉米外衣，里面排着整齐的金黄色玉米粒，煮熟后香甜软糯！"
        ),
        Animal(
            "potato", "土豆", "tǔ dòu", "Potato", "蔬菜", 0xFFA1887F, 0xFFF6F1EF, null, setOf(VEGETABLES),
            "圆滚滚的土豆长在土里，能做成土豆泥、炒土豆丝和香脆的薯条！"
        ),
        Animal(
            "cucumber", "黄瓜", "huáng guā", "Cucumber", "蔬菜", 0xFF43A047, 0xFFEAF6EB, null, setOf(VEGETABLES),
            "长长的绿黄瓜咬起来咔嚓咔嚓响，清脆爽口，水分非常充足！"
        ),
        Animal(
            "eggplant", "茄子", "qié zi", "Eggplant", "蔬菜", 0xFF7B1FA2, 0xFFF3E8F8, null, setOf(VEGETABLES),
            "茄子穿着亮晶晶的紫色外衣，煮熟后软软糯糯的，特别下饭！"
        ),
        Animal(
            "cabbage", "白菜", "bái cài", "Cabbage", "蔬菜", 0xFF66BB6A, 0xFFEDF7EE, null, setOf(VEGETABLES),
            "大白菜一层包着一层，菜帮白白的、菜叶绿绿的，煮汤清甜又暖和！"
        ),
        Animal(
            "bell_pepper", "甜椒", "tián jiāo", "Bell Pepper", "蔬菜", 0xFFEF5350, 0xFFFEECEC, null, setOf(VEGETABLES),
            "彩色甜椒像一个个圆圆的小灯笼，脆甜不辣，有红、黄、绿好几种颜色！"
        ),
        Animal(
            "onion", "洋葱", "yáng cōng", "Onion", "蔬菜", 0xFFAB47BC, 0xFFF6EBF8, null, setOf(VEGETABLES),
            "洋葱一层一层包得紧紧的，切开时释放的气味会让人忍不住流眼泪呢！"
        ),
        Animal(
            "garlic", "大蒜", "dà suàn", "Garlic", "蔬菜", 0xFF8D6E63, 0xFFF5F0EC, null, setOf(VEGETABLES),
            "剥开大蒜白白的外皮，里面是一瓣一瓣紧紧挨在一起的小蒜瓣，炒菜特别提香！"
        ),
        Animal(
            "mushroom", "蘑菇", "mó gu", "Mushroom", "蔬菜", 0xFF795548, 0xFFF4ECE8, null, setOf(VEGETABLES),
            "蘑菇像一把可爱的小雨伞，雨后常常悄悄钻出来，炖汤鲜美极了！"
        ),
        Animal(
            "pea", "豌豆", "wān dòu", "Pea", "蔬菜", 0xFF4CAF50, 0xFFEAF7EC, null, setOf(VEGETABLES),
            "绿色的豌豆荚像一艘小船，剥开里面整齐躺着一颗颗圆滚滚的小豌豆！"
        ),
        Animal(
            "sweet_potato", "红薯", "hóng shǔ", "Sweet Potato", "蔬菜", 0xFFD84315, 0xFFFCEBE6, null, setOf(VEGETABLES),
            "红薯又叫地瓜，冬天烤得热乎乎的烤红薯，剥开皮香甜软糯超好吃！"
        ),
        Animal(
            "chili_pepper", "辣椒", "là jiāo", "Chili Pepper", "蔬菜", 0xFFD32F2F, 0xFFFCE8E8, null, setOf(VEGETABLES),
            "红彤彤的辣椒弯弯尖尖的，尝起来火辣辣的，大人们炒菜很喜欢放它！"
        ),
        // 恐龙世界 (10种)
        Animal(
            "t_rex", "霸王龙", "bà wáng lóng", "T-Rex", "恐龙", 0xFF43A047, 0xFFEAF6EB, null, setOf(DINOSAURS),
            "霸王龙有着大大的脑袋和锋利的牙齿，虽然前爪短短的，但却是恐龙世界的大力士！"
        ),
        Animal(
            "brachiosaurus", "腕龙", "wàn lóng", "Brachiosaurus", "恐龙", 0xFF26A69A, 0xFFE6F6F4, null, setOf(DINOSAURS),
            "腕龙的脖子像长颈鹿一样高高伸向天空，可以轻松吃到大树最顶端的嫩叶子！"
        ),
        Animal(
            "triceratops", "三角龙", "sān jiǎo lóng", "Triceratops", "恐龙", 0xFF00897B, 0xFFE4F5F3, null, setOf(DINOSAURS),
            "三角龙头上长着三根结实的大角和盾牌一样的头盾，能勇敢地保护自己！"
        ),
        Animal(
            "stegosaurus", "剑龙", "jiàn lóng", "Stegosaurus", "恐龙", 0xFF689F38, 0xFFEEF6E8, null, setOf(DINOSAURS),
            "剑龙背上排着两排像大扇子一样的骨板，尾巴末端还长着四根尖尖的大刺！"
        ),
        Animal(
            "pterosaur", "翼龙", "yì lóng", "Pterosaur", "恐龙", 0xFF039BE5, 0xFFE3F5FD, null, setOf(DINOSAURS),
            "翼龙长着大大的翅膀，是最早能在蓝天上自由翱翔的远古飞行爬行动物！"
        ),
        Animal(
            "ankylosaurus", "甲龙", "jiǎ lóng", "Ankylosaurus", "恐龙", 0xFF8D6E63, 0xFFF5EFEA, null, setOf(DINOSAURS),
            "甲龙全身披着厚厚的骨质铠甲，尾巴末端还长着一个大铁锤一样的尾锤！"
        ),
        Animal(
            "velociraptor", "迅猛龙", "xùn měng lóng", "Velociraptor", "恐龙", 0xFFFF7043, 0xFFFFEDE6, null, setOf(DINOSAURS),
            "迅猛龙身材轻巧、聪明灵活，奔跑速度飞快，是恐龙里的短跑小冠军！"
        ),
        Animal(
            "spinosaurus", "棘龙", "jí lóng", "Spinosaurus", "恐龙", 0xFF2E7D32, 0xFFE8F5E9, null, setOf(DINOSAURS),
            "棘龙背上长着一面超高的大帆，既能在陆地上行走，又很擅长在水里抓大鱼！"
        ),
        Animal(
            "parasaurolophus", "副栉龙", "fù zhì lóng", "Parasaurolophus", "恐龙", 0xFF9CCC65, 0xFFF2F8EA, null, setOf(DINOSAURS),
            "副栉龙头顶长着一根弯弯的长冠，吹气时能像小喇叭一样发出响亮的声音！"
        ),
        Animal(
            "plesiosaur", "蛇颈龙", "shé jǐng lóng", "Plesiosaur", "恐龙", 0xFF1E88E5, 0xFFE6F2FD, null, setOf(DINOSAURS),
            "蛇颈龙生活在远古大海里，长着细长的脖子和四个船桨一样的鳍脚，游得超级优雅！"
        ),
        // 日常用品 (12种)
        Animal(
            "toothbrush", "牙刷", "yá shuā", "Toothbrush", "生活", 0xFF29B6F6, 0xFFE6F6FE, null, setOf(DAILY_ITEMS),
            "每天早晚用牙刷轻轻刷牙，能把藏在牙缝里的小细菌赶走，牙齿白白又健康！"
        ),
        Animal(
            "cup", "水杯", "shuǐ bēi", "Cup", "生活", 0xFFFF8A65, 0xFFFFEFE9, null, setOf(DAILY_ITEMS),
            "口渴的时候拿起自己的小水杯多喝温开水，身体才会充满活力哦！"
        ),
        Animal(
            "umbrella", "雨伞", "yǔ sǎn", "Umbrella", "生活", 0xFF7E57C2, 0xFFF1ECFA, null, setOf(DAILY_ITEMS),
            "下雨天撑开大大的雨伞，雨滴就会啪嗒啪嗒落在伞面上，不会淋湿衣服啦！"
        ),
        Animal(
            "clock", "时钟", "shí zhōng", "Clock", "生活", 0xFFE53935, 0xFFFDEAEA, null, setOf(DAILY_ITEMS),
            "时钟表面有长长的分针和短短的时针，滴答滴答走着告诉我们现在几点啦！"
        ),
        Animal(
            "backpack", "书包", "shū bāo", "Backpack", "学习", 0xFFFF7043, 0xFFFFEDE6, null, setOf(DAILY_ITEMS),
            "背上可爱的小书包，里面装着绘本、水杯和文具，开开心心去幼儿园和学校！"
        ),
        Animal(
            "chair", "椅子", "yǐ zi", "Chair", "家具", 0xFF8D6E63, 0xFFF5EFEA, null, setOf(DAILY_ITEMS),
            "稳稳的小椅子有四条腿和靠背，吃饭看书时坐端正对小脊柱最好啦！"
        ),
        Animal(
            "bed", "床", "chuáng", "Bed", "家具", 0xFF5C6BC0, 0xFFECEFFA, null, setOf(DAILY_ITEMS),
            "软绵绵的大床铺着暖暖的被子，晚上躺上去做个甜甜的美梦，长高高！"
        ),
        Animal(
            "telephone", "电话", "diàn huà", "Telephone", "生活", 0xFFE53935, 0xFFFDEAEA, null, setOf(DAILY_ITEMS),
            "电话铃铃一响，不管爸爸妈妈爷爷奶奶在多远的地方，都能听到他们的声音！"
        ),
        Animal(
            "scissors", "剪刀", "jiǎn dāo", "Scissors", "文具", 0xFF78909C, 0xFFEDF2F4, null, setOf(DAILY_ITEMS),
            "剪刀可以剪彩纸做漂亮的手工，小朋友使用安全剪刀时要小心小手哦！"
        ),
        Animal(
            "key", "钥匙", "yào shi", "Key", "生活", 0xFFF9A825, 0xFFFFF8E1, null, setOf(DAILY_ITEMS),
            "每把钥匙都有自己独特的齿纹，轻轻一转咔哒一声就能打开对应的门锁！"
        ),
        Animal(
            "book", "书本", "shū běn", "Book", "学习", 0xFF42A5F5, 0xFFE8F4FE, null, setOf(DAILY_ITEMS),
            "翻开彩色的书本就像打开宝箱，里面藏着数不清的童话故事和神奇知识！"
        ),
        Animal(
            "television", "电视", "diàn shì", "Television", "家电", 0xFF546E7A, 0xFFECEFF1, null, setOf(DAILY_ITEMS),
            "电视屏幕会播放精彩的动画片和纪录片，看一会儿要记得休息保护眼睛哦！"
        ),
        // 自然天气 & 宇宙 (12种)
        Animal(
            "sun", "太阳", "tài yáng", "Sun", "宇宙", 0xFFFF9800, 0xFFFFF4E0, null, setOf(NATURE_SPACE),
            "太阳是一颗发光发热的大火球，每天清晨升起来给我们带来光明和温暖！"
        ),
        Animal(
            "moon", "月亮", "yuè liang", "Moon", "宇宙", 0xFFFBC02D, 0xFFFFF9E2, null, setOf(NATURE_SPACE),
            "月亮围绕着地球转，有时像圆圆的大玉盘，有时又像弯弯的小船挂在夜空！"
        ),
        Animal(
            "star", "星星", "xīng xing", "Star", "宇宙", 0xFFFFA000, 0xFFFFF5E0, null, setOf(NATURE_SPACE),
            "夜空中一闪一闪的小星星其实大多是遥远的恒星，离我们非常非常远呢！"
        ),
        Animal(
            "rainbow", "彩虹", "cǎi hóng", "Rainbow", "天气", 0xFFEC407A, 0xFFFDEBF2, null, setOf(NATURE_SPACE),
            "雨后太阳出来时，阳光穿过小水滴就会变出红橙黄绿青蓝紫七彩彩虹桥！"
        ),
        Animal(
            "cloud", "白云", "bái yún", "Cloud", "天气", 0xFF42A5F5, 0xFFE8F4FE, null, setOf(NATURE_SPACE),
            "天空飘浮的白云像软软的棉花糖，其实是无数小小水滴聚在一起变成的！"
        ),
        Animal(
            "rain", "下雨", "xià yǔ", "Rain", "天气", 0xFF039BE5, 0xFFE3F5FD, null, setOf(NATURE_SPACE),
            "云朵里的小水滴越变越重就会落下来变成雨，帮大树和小花喝饱水！"
        ),
        Animal(
            "snowflake", "雪花", "xuě huā", "Snowflake", "天气", 0xFF29B6F6, 0xFFE6F6FE, null, setOf(NATURE_SPACE),
            "冬天飘落的每一片小雪花几乎都有六个角，而且每片花纹都独一无二！"
        ),
        Animal(
            "lightning", "闪电", "shǎn diàn", "Lightning", "天气", 0xFFF9A825, 0xFFFFF8E1, null, setOf(NATURE_SPACE),
            "雷雨天云层摩擦会产生亮亮的闪电，光跑得比声音快，所以先看到闪电才听到雷声！"
        ),
        Animal(
            "earth", "地球", "dì qiú", "Earth", "宇宙", 0xFF1E88E5, 0xFFE6F2FD, null, setOf(NATURE_SPACE),
            "地球是我们美丽的蓝色家园，表面大部分被大海覆盖，还有陆地和云朵！"
        ),
        Animal(
            "saturn", "土星", "tǔ xīng", "Saturn", "宇宙", 0xFFD88342, 0xFFFDF0E5, null, setOf(NATURE_SPACE),
            "土星腰间戴着一圈超漂亮的星环，其实是由无数冰块和石头组成的哦！"
        ),
        Animal(
            "volcano", "火山", "huǒ shān", "Volcano", "自然", 0xFFD84315, 0xFFFCEBE6, null, setOf(NATURE_SPACE),
            "火山是大自然的能量出口，地底滚烫的岩浆有时会像烟花一样从山顶喷出来！"
        ),
        Animal(
            "rocket", "火箭", "huǒ jiàn", "Rocket", "宇宙", 0xFFE53935, 0xFFFDEAEA, null, setOf(NATURE_SPACE),
            "中国长征大火箭喷出熊熊火焰轰隆隆飞向太空，能把宇航员和卫星送上宇宙！"
        ),
    )

    fun animalsFor(category: AnimalCategory): List<Animal> =
        animals.filter { it.matches(category) }
}
