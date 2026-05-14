package com.example.apnasarthi.utils

import com.example.apnasarthi.domain.model.Category
import com.example.apnasarthi.domain.model.EssentialItem

object CommonUtils {

    val phone = "919431931870"

    val categories = listOf(

        // Staples & Grains
        Category(
            title = "Staples & Grains",
            items = listOf(

                EssentialItem("Rice", 50.0, "1 KG"),
                EssentialItem("Wheat Flour (Atta)", 45.0, "1 KG"),
                EssentialItem("Maida", 40.0, "1 KG"),
                EssentialItem("Suji (Rava)", 38.0, "500 GM"),
                EssentialItem("Poha", 35.0, "500 GM"),
                EssentialItem("Besan", 60.0, "1 KG")
            )
        ),

        // Pulses (Dal)
        Category(
            title = "Pulses (Dal)",
            items = listOf(

                EssentialItem("Arhar Dal", 120.0, "1 KG"),
                EssentialItem("Chana Dal", 90.0, "1 KG"),
                EssentialItem("Moong Dal", 110.0, "1 KG"),
                EssentialItem("Masoor Dal", 95.0, "1 KG"),
                EssentialItem("Urad Dal", 130.0, "1 KG"),
                EssentialItem("Rajma", 140.0, "1 KG"),
                EssentialItem("Kabuli Chana", 150.0, "1 KG")
            )
        ),

        // Oils & Fats
        Category(
            title = "Oils & Fats",
            items = listOf(

                EssentialItem("Mustard Oil", 180.0, "1 L"),
                EssentialItem("Refined Oil", 160.0, "1 L"),
                EssentialItem("Ghee", 320.0, "500 ML"),
                EssentialItem("Butter", 55.0, "100 GM")
            )
        ),

        // Spices & Masala
        Category(
            title = "Spices & Masala",
            items = listOf(

                EssentialItem("Salt", 25.0, "1 KG"),
                EssentialItem("Turmeric Powder", 40.0, "200 GM"),
                EssentialItem("Red Chilli Powder", 60.0, "200 GM"),
                EssentialItem("Coriander Powder", 50.0, "200 GM"),
                EssentialItem("Garam Masala", 70.0, "100 GM"),
                EssentialItem("Jeera", 80.0, "100 GM"),
                EssentialItem("Mustard Seeds", 35.0, "100 GM"),
                EssentialItem("Hing", 25.0, "50 GM")
            )
        ),

        // Sugar & Sweeteners
        Category(
            title = "Sugar & Sweeteners",
            items = listOf(

                EssentialItem("Sugar", 45.0, "1 KG"),
                EssentialItem("Jaggery", 60.0, "1 KG"),
                EssentialItem("Honey", 120.0, "250 ML")
            )
        ),

        // Packaged & Daily Use
        Category(
            title = "Packaged & Daily Use",
            items = listOf(

                EssentialItem("Tea", 140.0, "500 GM"),
                EssentialItem("Coffee", 180.0, "200 GM"),
                EssentialItem("Biscuits", 20.0, "1 Pack"),
                EssentialItem("Noodles", 15.0, "1 Pack"),
                EssentialItem("Namkeen", 30.0, "250 GM"),
                EssentialItem("Pickle", 90.0, "500 GM")
            )
        ),

        // Dairy Items
        Category(
            title = "Dairy Items",
            items = listOf(

                EssentialItem("Milk", 30.0, "500 ML"),
                EssentialItem("Curd", 35.0, "500 GM"),
                EssentialItem("Paneer", 90.0, "250 GM")
            )
        ),

        // Vegetables
        Category(
            title = "Vegetables",
            items = listOf(

                EssentialItem("Potato", 25.0, "1 KG"),
                EssentialItem("Onion", 35.0, "1 KG"),
                EssentialItem("Tomato", 40.0, "1 KG"),
                EssentialItem("Garlic", 120.0, "250 GM"),
                EssentialItem("Ginger", 80.0, "250 GM")
            )
        ),

        // Fruits
        Category(
            title = "Fruits",
            items = listOf(

                EssentialItem("Banana", 40.0, "1 Dozen"),
                EssentialItem("Apple", 120.0, "1 KG")
            )
        ),

        // Household Essentials
        Category(
            title = "Household Essentials",
            items = listOf(

                EssentialItem("Bath Soap", 35.0, "1 Piece"),
                EssentialItem("Washing Soap", 20.0, "1 Piece"),
                EssentialItem("Detergent Powder", 110.0, "1 KG"),
                EssentialItem("Toothpaste", 55.0, "150 GM"),
                EssentialItem("Toothbrush", 25.0, "1 Piece"),
                EssentialItem("Matchbox", 5.0, "1 Box")
            )
        )
    )

    val farmCategories = listOf(
        Category(
            title = "Farming Inputs",
            items = listOf(
                EssentialItem("Cattle Feed", 50.0, "1"),
                EssentialItem("Fertilizers", 155.0, "1"),
                EssentialItem("Pesticides", 40.0, "1")
            )
        ),
        Category(
            title = "Equipment & Machinery",
            items = listOf(
                EssentialItem("Tractor Rental", 700.0, "1"),
                EssentialItem("Harvester / Thresher", 1155.0, "1"),
                EssentialItem("Spray Machines", 400.0, "1"),
                EssentialItem("JCB Rental", 2400.0, "1")
            )
        ),
    )

    val bookCategories = listOf(
        Category(
            title = "Local Jobs",
            items = listOf(
                EssentialItem("Farm Labour", 50.0, "1"),
                EssentialItem("Construction Labour", 155.0, "1"),
                EssentialItem("Loading / Unloading", 40.0, "1")
            )
        ),
        Category(
            title = "Skilled Workers",
            items = listOf(
                EssentialItem("Electrician", 700.0, "1"),
                EssentialItem("Plumber", 1155.0, "1"),
                EssentialItem("Carpenter", 400.0, "1"),
                EssentialItem("Painter", 2400.0, "1")
            )
        ),
        Category(
            title = "Drivers",
            items = listOf(
                EssentialItem("Tractor Driver", 50.0, "1"),
                EssentialItem("Auto / E-rickshaw Driver", 155.0, "1")
            )
        ),
        Category(
            title = "Repair Services",
            items = listOf(
                EssentialItem("Motor Repair", 700.0, "1"),
                EssentialItem("Battery Repair", 1155.0, "1"),
                EssentialItem("Pipe Repair", 400.0, "1"),
                EssentialItem("Furniture Making", 2400.0, "1"),
                EssentialItem("Bike Mechanic", 2400.0, "1"),
                EssentialItem("Tractor Mechanic", 2400.0, "1"),
            )
        ),
        Category(
            title = "Home Maintenance",
            items = listOf(
                EssentialItem("Painter", 700.0, "1"),
                EssentialItem("Mason (Rajmistri)", 1155.0, "1"),
                EssentialItem("Wall Putty", 400.0, "1"),
                EssentialItem("Tile Mistry", 2400.0, "1"),
                EssentialItem("Roof Casting Mistry", 2400.0, "1")
            )
        ),
    )

    val transportCategories = listOf(
        Category(
            title = "Ride Services",
            items = listOf(
                EssentialItem("Bike Ride", 50.0, "1"),
                EssentialItem("Auto Ride", 155.0, "1"),
                EssentialItem("Car Ride", 40.0, "1")
            )
        )
    )

    val sellCategories = listOf(
        Category(
            title = "Grain",
            items = listOf(
                EssentialItem("Rice Grain", 50.0, "1"),
                EssentialItem("Wheat Grain", 155.0, "1"),
                EssentialItem("Mustard Seed", 40.0, "1"),
                EssentialItem("Maize", 155.0, "1"),
                EssentialItem("Pulses", 40.0, "1"),
                EssentialItem("Other", 40.0, "1")
            )
        ),
        Category(
            title = "Dairy Products",
            items = listOf(
                EssentialItem("Milk", 700.0, "1"),
                EssentialItem("Dahi", 1155.0, "1"),
                EssentialItem("Paneer", 400.0, "1"),
                EssentialItem("Ghee", 2400.0, "1"),
                EssentialItem("Other", 400.0, "1")
            )
        ),
        Category(
            title = "Animal",
            items = listOf(
                EssentialItem("Cow", 700.0, "1"),
                EssentialItem("Buffalo", 1155.0, "1"),
                EssentialItem("Goat", 400.0, "1"),
                EssentialItem("Pig", 2400.0, "1"),
                EssentialItem("Sheep", 400.0, "1"),
                EssentialItem("Other", 400.0, "1")
            )
        )
    )

    val onlineCategories = listOf(
        Category(
            title = "Digital & Government Services",
            items = listOf(
                EssentialItem("Account Opening", 50.0, "1"),
                EssentialItem("Cash Withdrawal", 155.0, "1"),
                EssentialItem("Caste Certificate", 40.0, "1"),
                EssentialItem("Residential Certificate", 50.0, "1"),
                EssentialItem("Income Certificate", 155.0, "1"),
                EssentialItem("Railway Train Booking", 40.0, "1"),
                EssentialItem("Bus Booking", 50.0, "1"),
                EssentialItem("Electric Bill Payment", 155.0, "1"),
                EssentialItem("Land Lagan", 40.0, "1"),
                EssentialItem("Microfinance / Loan Agents", 40.0, "1"),
                EssentialItem("Insurance Agents", 50.0, "1"),
                EssentialItem("Aadhaar Services", 155.0, "1"),
                EssentialItem("PAN Card Services", 40.0, "1"),
                EssentialItem("Online Form Filling", 50.0, "1"),
                EssentialItem("Government Schemes Help", 155.0, "1")
            )
        )
    )

    fun riderDetailsMessage(
        riderName: String,
        riderPhone: String,
        vehicleType: String,
        pickupAddress: String,
        dropAddress: String,
        orderId: String
    ): String {

        return buildString {

            append("🚚 *NEW DELIVERY ASSIGNMENT*\n")
            append("══════════════════════\n\n")

            append("🆔 *Order ID:* $orderId\n\n")

            append("👤 *Rider Details*\n")
            append("Name    : $riderName\n")
            append("Phone   : $riderPhone\n")
            append("Vehicle : $vehicleType\n\n")

            append("📍 *Trip Details*\n")
            append("Pickup  : $pickupAddress\n")
            append("Drop    : $dropAddress\n\n")

            append("⚡ *Instructions*\n")
            append("• Please reach pickup location on time\n")
            append("• Handle items with care\n")
            append("• Share live location during trip\n\n")

            append("📞 For support contact admin\n")
            append("Thank you 🙏")
        }
    }

}