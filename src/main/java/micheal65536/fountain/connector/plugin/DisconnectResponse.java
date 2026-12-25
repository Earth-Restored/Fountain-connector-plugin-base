package micheal65536.fountain.connector.plugin;

import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class DisconnectResponse {
	public record RewardSummaryItem(int type, int amount, UUID itemUuid) {
	}

	public record ChestRewardItem(UUID itemUuid, int count) {
	}

	public final @Nullable Long buildplatesStreamVersion;
	public final @Nullable Long challengesStreamVersion;
	public final @Nullable Long profilesStreamVersion;
	public final @Nullable Long craftingStreamVersion;
	public final @Nullable Long inventoryStreamVersion;
	public final @Nullable Long smeltingStreamVersion;
	public final @Nullable Long tokensStreamVersion;
	public final List<RewardSummaryItem> rewardSummary;
	public final Map<UUID, Integer> collectedItems;
	public final List<ChestRewardItem> adventureChestRewards;
	public final int adventureChestRarity;
	public final List<UUID> rewardedTokens;
	public final List<String> brokenBlocks;
	public final boolean hasDied;
	public final int mobsKilledXp;
	public final int boostBonusXp;

	public DisconnectResponse() {
		this(null, null, null, null, null, null, null,
				Collections.emptyList(), Collections.emptyMap(), Collections.emptyList(),
				6, Collections.emptyList(), Collections.emptyList(), false, 0, 0);
	}

	public DisconnectResponse(
			@Nullable Long buildplatesStreamVersion,
			@Nullable Long challengesStreamVersion,
			@Nullable Long profilesStreamVersion,
			@Nullable Long craftingStreamVersion,
			@Nullable Long inventoryStreamVersion,
			@Nullable Long smeltingStreamVersion,
			@Nullable Long tokensStreamVersion,
			@Nullable List<RewardSummaryItem> rewardSummary,
			@Nullable Map<UUID, Integer> collectedItems,
			@Nullable List<ChestRewardItem> adventureChestRewards,
			int adventureChestRarity,
			@Nullable List<UUID> rewardedTokens,
			@Nullable List<String> brokenBlocks,
			boolean hasDied) {
		this(buildplatesStreamVersion, challengesStreamVersion, profilesStreamVersion,
				craftingStreamVersion, inventoryStreamVersion, smeltingStreamVersion, tokensStreamVersion,
				rewardSummary, collectedItems, adventureChestRewards, adventureChestRarity,
				rewardedTokens, brokenBlocks, hasDied, 0, 0);
	}

	public DisconnectResponse(
			@Nullable Long buildplatesStreamVersion,
			@Nullable Long challengesStreamVersion,
			@Nullable Long profilesStreamVersion,
			@Nullable Long craftingStreamVersion,
			@Nullable Long inventoryStreamVersion,
			@Nullable Long smeltingStreamVersion,
			@Nullable Long tokensStreamVersion,
			@Nullable List<RewardSummaryItem> rewardSummary,
			@Nullable Map<UUID, Integer> collectedItems,
			@Nullable List<ChestRewardItem> adventureChestRewards,
			int adventureChestRarity,
			@Nullable List<UUID> rewardedTokens,
			@Nullable List<String> brokenBlocks,
			boolean hasDied,
			int mobsKilledXp,
			int boostBonusXp) {
		this.buildplatesStreamVersion = buildplatesStreamVersion;
		this.challengesStreamVersion = challengesStreamVersion;
		this.profilesStreamVersion = profilesStreamVersion;
		this.craftingStreamVersion = craftingStreamVersion;
		this.inventoryStreamVersion = inventoryStreamVersion;
		this.smeltingStreamVersion = smeltingStreamVersion;
		this.tokensStreamVersion = tokensStreamVersion;
		this.rewardSummary = rewardSummary != null ? rewardSummary : Collections.emptyList();
		this.collectedItems = collectedItems != null ? collectedItems : Collections.emptyMap();
		this.adventureChestRewards = adventureChestRewards != null ? adventureChestRewards : Collections.emptyList();
		this.adventureChestRarity = adventureChestRarity;
		this.rewardedTokens = rewardedTokens != null ? rewardedTokens : Collections.emptyList();
		this.brokenBlocks = brokenBlocks != null ? brokenBlocks : Collections.emptyList();
		this.hasDied = hasDied;
		this.mobsKilledXp = mobsKilledXp;
		this.boostBonusXp = boostBonusXp;
	}
}
