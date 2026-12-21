package io.deznic.expensetracker.data.model

/**
 * Two-tier taxonomy for labeling expenses and line items.
 *
 * Tier 1 values represent spending priority (0 = highest, 4 = savings/investment).
 * Tier 2 values categorize the type of good or service.
 */
enum class ETag {
    /** Empty or unassigned tag. */
    NONE,
    /** Non-negotiable, mandatory spending (priority 0). */
    ESSENTIAL,
    /** Unavoidable or unexpected spending (priority 0). */
    ACCIDENTAL,
    /** Debt obligation to be paid ASAP (priority 1). */
    DEBT,
    /** Required spending with available alternatives (priority 1). */
    NECESSARY,
    /** Optional, discretionary spending (priority 3). */
    LEISURE,
    /** Investment or savings contribution (priority 4). */
    INVESTMENT,

    /** Laundry services or supplies. */
    LAUNDRY,
    /** Daily consumables such as food and beverages. */
    CONSUMABLES,
    /** Commuting, fuel, and transit costs. */
    TRANSPORT,
    /** Internet, Wi-Fi, or mobile data plans. */
    INTERNET,
    /** Electricity bills or power tokens. */
    ELECTRICITY,
    /** Everyday household goods. */
    COMMODITIES,
    /** Gadgets, hardware, and accessories. */
    ELECTRONICS,
    /** General utility services. */
    UTILITY
}

/**
 * Wrapper holding a list of [ETag] values assigned to an expense or line item.
 *
 * @property Tags List of tags, defaulting to a single [ETag.NONE] entry.
 */
class ETags (
    val Tags: List<ETag> = mutableListOf(ETag.NONE)
)
