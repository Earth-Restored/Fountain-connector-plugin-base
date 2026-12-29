package micheal65536.fountain.connector.plugin;

import org.jetbrains.annotations.NotNull;

public final class PlayerLoginInfo {
	@NotNull
	public final String uuid;
	@NotNull
	public final String joinCode;

	public PlayerLoginInfo(@NotNull String uuid) {
		this(uuid, "");
	}

	public PlayerLoginInfo(@NotNull String uuid, @NotNull String joinCode) {
		this.uuid = uuid;
		this.joinCode = joinCode;
	}
}