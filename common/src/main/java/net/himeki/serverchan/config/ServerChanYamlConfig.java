package net.himeki.serverchan.config;

import de.exlll.configlib.Comment;
import de.exlll.configlib.Configuration;

import java.util.ArrayList;
import java.util.List;

/**
 * ConfigLib-based YAML configuration for ServerChan.
 * This configuration is platform-independent and works across all loaders
 * (Fabric, Forge, NeoForge, Spigot).
 */
@Configuration
public class ServerChanYamlConfig {

    @Comment({"", "Enable or disable ServerChan globally", "全局启用或禁用 ServerChan", "ServerChanをグローバルに有効化または無効化"})
    public boolean enabled = true;

    @Comment({"", "OpenAI API configuration", "OpenAI API 配置", "OpenAI API 設定"})
    public OpenAIConfig openai = new OpenAIConfig();

    @Comment({"", "Intention Checker - determines when AI should respond", "意图检查器 - 决定AI何时应该响应", "意図チェッカー - AIがいつ応答すべきかを決定"})
    public IntentionCheckerConfig intention = new IntentionCheckerConfig();

    @Comment({"", "Bot behavior and personality settings", "机器人行为和个性设置", "ボットの動作とパーソナリティ設定"})
    public BotConfig bot = new BotConfig();

    @Comment({"", "Game event monitoring settings", "游戏事件监控设置", "ゲームイベント監視設定"})
    public EventsConfig events = new EventsConfig();

    @Comment({"", "Localization settings", "本地化设置", "ローカライゼーション設定"})
    public LocalizationConfig localization = new LocalizationConfig();

    @Comment({"", "Debug settings", "调试设置", "デバッグ設定"})
    public DebugConfig debug = new DebugConfig();

    /**
     * OpenAI API configuration
     */
    @Configuration
    public static class OpenAIConfig {
        @Comment({"", "API key for OpenAI authentication", "OpenAI API密钥", "OpenAI 認証用 API キー"})
        public String apiKey = "";

        @Comment({"", "Base URL for OpenAI API (can be changed for proxies or compatible services)", "IMPORTANT: Must include /v1 path (e.g., https://api.openai.com/v1)", "OpenAI API基础URL (可用于代理或兼容服务)", "重要: 必须包含 /v1 路径 (例如: https://api.openai.com/v1)", "OpenAI API のベースURL (プロキシまたは互換サービスに変更可能)", "重要: /v1 パスを含める必要があります (例: https://api.openai.com/v1)"})
        public String baseUrl = "https://api.openai.com/v1";

        @Comment({"", "AI model to use for generating responses", "用于生成响应的AI模型", "応答生成に使用するAIモデル"})
        public String model = "gpt-5.1";

        @Comment({"", "Fallback models to try if the primary model fails (rate limit, timeout, etc.)", "主模型失败时尝试的备选模型 (限流、超时等)", "プライマリモデルが失敗した場合に試すフォールバックモデル (レート制限、タイムアウトなど)"})
        public List<String> fallbackModels = new ArrayList<>();

        @Comment({"", "Temperature controls randomness (0=deterministic, 2=very random)", "温度控制随机性 (0=确定性, 2=非常随机)", "温度はランダム性を制御 (0=確定的, 2=非常にランダム)"})
        public double temperature = 1.0;

        @Comment({"", "System prompts for AI behavior", "系统提示词配置", "AI動作用のシステムプロンプト"})
        public PromptsConfig prompts = new PromptsConfig();

        @Configuration
        public static class PromptsConfig {
            @Comment({"", "System message that defines AI's behavior and response style", "定义AI行为和响应风格的系统消息", "AIの動作と応答スタイルを定義するシステムメッセージ"})
            public String responseGenerationSystemMessage = ServerChanConfigBase.DEFAULT_RESPONSE_GENERATION_PROMPT;

            @Comment({"", "Short system message used for casual mentions that do not need the full server guide (greetings, jokes, small talk)", "用于无需完整服务器指南的 Casual 提及的简短系统消息 (问候、玩笑、闲聊)", "完全なサーバーガイドが不要な Casual な言及に使う短いシステムメッセージ (挨拶、冗談、雑談)"})
            public String liteResponseSystemMessage = ServerChanConfigBase.DEFAULT_LITE_RESPONSE_SYSTEM_MESSAGE;
        }
    }

    /**
     * Intention Checker configuration for AI response decision-making
     */
    @Configuration
    public static class IntentionCheckerConfig {
        @Comment({"", "Enable intention checking to filter when AI should respond", "启用意图检查以过滤AI何时应该响应", "AIがいつ応答すべきかをフィルタリングする意図チェックを有効化"})
        public boolean enabled = true;

        @Comment({"", "Use fast path for intention checking (skips some checks for speed)", "使用快速路径进行意图检查 (跳过部分检查以提高速度)", "意図チェックに高速パスを使用 (速度向上のため一部のチェックをスキップ)"})
        public boolean useFastPath = false;

        @Comment({"", "Run a short mention gate check before answering messages that mention the bot. Only messages that pass it get the full system prompt, saving a lot of tokens (only used when onlyRespondToMention is enabled)", "在响应提及机器人的消息前先运行简短的提及判定。只有通过判定的消息才会收到完整系统提示词，可大幅节省token (仅在启用onlyRespondToMention时生效)", "ボットに言及したメッセージに応答する前に短いメンション判定を実行します。通過したメッセージだけが完全なシステムプロンプトを受け取るため、トークンを大幅に節約できます (onlyRespondToMentionが有効な場合のみ)"})
        public boolean checkMentions = true;

        @Comment({"", "Minimum probability threshold for AI to respond (0.0-1.0)", "AI响应的最小概率阈值 (0.0-1.0)", "AIが応答する最小確率閾値 (0.0-1.0)"})
        public double responseProbabilityThreshold = 0.5;

        @Comment({"", "Number of recent messages to include in context for intention checking", "意图检查时包含的最近消息数量", "意図チェックのコンテキストに含める最近のメッセージ数"})
        public int contextLength = 20;

        @Comment({"", "API key for intention checker (leave empty to use main OpenAI key)", "意图检查器的API密钥 (留空则使用主OpenAI密钥)", "意図チェッカー用のAPIキー (空白の場合はメインのOpenAIキーを使用)"})
        public String apiKey = "";

        @Comment({"", "Base URL for intention checker API (leave empty to use main URL)", "IMPORTANT: Must include /v1 path if using OpenAI-compatible API", "意图检查器的API基础URL (留空则使用主URL)", "重要: 如使用OpenAI兼容API，必须包含 /v1 路径", "意図チェッカーAPIのベースURL (空白の場合はメインURLを使用)", "重要: OpenAI互換APIを使用する場合は /v1 パスを含める必要があります"})
        public String baseUrl = "";

        @Comment({"", "Model for intention checking (usually a faster/cheaper model)", "Personal recommendation: qwen3-235b-a22b-2507 via Cerebras", "用于意图检查的模型 (通常使用更快/更便宜的模型)", "个人推荐: 通过 Cerebras 使用 qwen3-235b-a22b-2507", "意図チェック用のモデル (通常はより高速/安価なモデル)", "個人的な推奨: Cerebras経由でqwen3-235b-a22b-2507"})
        public String model = "gpt-4o-mini";

        @Comment({"", "Prompts for intention checking system", "意图检查系统的提示词", "意図チェックシステムのプロンプト"})
        public IntentionPromptsConfig prompts = new IntentionPromptsConfig();

        @Configuration
        public static class IntentionPromptsConfig {
            @Comment({"", "System message for intention checker to determine if AI should respond", "意图检查器的系统消息，用于确定AI是否应该响应", "AIが応答すべきかを判断する意図チェッカーのシステムメッセージ"})
            public String systemMessage = ServerChanConfigBase.DEFAULT_INTENTION_CHECKING_PROMPT;

            @Comment({"", "Short system message for the mention gate. Decides if a message that mentioned the bot is actually addressed to it", "提及判定使用的简短系统消息，用于判断提到机器人的消息是否真的在对它说话", "メンション判定用の短いシステムメッセージ。ボットに言及したメッセージが本当にボット宛てかを判断します"})
            public String mentionSystemMessage = ServerChanConfigBase.DEFAULT_MENTION_GATE_PROMPT;
        }
    }

    /**
     * Bot behavior and personality settings
     */
    @Configuration
    public static class BotConfig {
        @Comment({"", "Color code for bot chat (without §). Examples: b=aqua, e=yellow, a=green, c=red", "机器人聊天颜色代码 (不含§)。例如: b=青色, e=黄色, a=绿色, c=红色", "ボットチャットのカラーコード (§なし)。例: b=水色, e=黄色, a=緑, c=赤"})
        public String color = "b";

        @Comment({"", "Timezone for time-related functions (e.g., UTC, America/New_York, Asia/Shanghai)", "时区设置 (例如: UTC, America/New_York, Asia/Shanghai)", "時刻関連機能のタイムゾーン (例: UTC, America/New_York, Asia/Tokyo)"})
        public String timeZone = "UTC";

        @Comment({"", "Number of messages to keep in conversation context", "保留在对话上下文中的消息数量", "会話コンテキストに保持するメッセージ数"})
        public int contextSize = 20;

        @Comment({"", "Inherit permissions from command source when executing commands", "执行命令时继承命令源的权限", "コマンド実行時にコマンドソースから権限を継承"})
        public boolean inheritCmdSourcePermission = true;

        @Comment({""})
        public boolean disableDevEasterEgg = false;

        @Comment({"", "Only respond to messages that mention the bot (saves AI tokens)", "仅响应提及机器人的消息 (节省AI代币)", "ボットに言及したメッセージのみに応答 (AIトークン節約)"})
        public boolean onlyRespondToMention = false;

        @Comment({"", "Keywords that trigger bot response when onlyRespondToMention is enabled (case-insensitive)", "启用onlyRespondToMention时触发机器人响应的关键词 (不区分大小写)", "onlyRespondToMention有効時にボット応答をトリガーするキーワード (大文字小文字不問)"})
        public List<String> mentionKeywords = new ArrayList<>(java.util.Arrays.asList("Joi"));
    }

    /**
     * Game event monitoring configuration
     */
    @Configuration
    public static class EventsConfig {
        @Comment({"", "Enable monitoring and responding to game events", "启用游戏事件监控和响应", "ゲームイベントの監視と応答を有効化"})
        public boolean enabled = true;

        @Comment({"", "Monitor player join/leave events", "监控玩家加入/离开事件", "プレイヤーの参加/退出イベントを監視"})
        public boolean joinLeaveEvents = true;

        @Comment({"", "Monitor player death events", "监控玩家死亡事件", "プレイヤーの死亡イベントを監視"})
        public boolean deathEvents = true;

        @Comment({"", "Monitor player advancement/achievement events", "监控玩家进度/成就事件", "プレイヤーの進捗/実績イベントを監視"})
        public boolean advancementEvents = false;

        @Comment({"", "Monitor and process chat messages", "监控和处理聊天消息", "チャットメッセージの監視と処理"})
        public boolean chatEvents = true;
    }

    /**
     * Localization settings
     */
    @Configuration
    public static class LocalizationConfig {
        @Comment({"", "Language/locale code (e.g., en, ja, zh_CN)", "语言/地区代码 (例如: en, ja, zh_CN)", "言語/ロケールコード (例: en, ja, zh_CN)"})
        public String locale = "en";

        @Comment({"", "Automatically detect system locale if locale is not set", "如果未设置语言，则自动检测系统语言", "ロケールが設定されていない場合、システムロケールを自動検出"})
        public boolean autoDetect = true;
    }

    /**
     * Debug settings
     */
    @Configuration
    public static class DebugConfig {
        @Comment({"", "Enable debug file logging", "启用调试文件日志", "デバッグファイルロギングを有効化"})
        public boolean enableFileLogging = false;
    }

    /**
     * Convert this hierarchical config to the flat base config for backwards compatibility
     */
    public ServerChanConfigBase toBase() {
        ServerChanConfigBase base = new ServerChanConfigBase();

        base.enabled = enabled;

        // Localization
        base.locale = localization.locale;

        // OpenAI settings
        base.openaiApiKey = openai.apiKey;
        base.openaiBaseUrl = openai.baseUrl;
        base.model = openai.model;
        base.fallbackModels = new ArrayList<>(openai.fallbackModels);
        base.temperature = openai.temperature;
        base.responseGenerationSystemMessage = openai.prompts.responseGenerationSystemMessage;
        base.liteResponseSystemMessage = openai.prompts.liteResponseSystemMessage;

        // Intention checker settings
        base.useIntentionChecker = intention.enabled;
        base.useFastPathIntentionChecker = intention.useFastPath;
        base.responseProbabilityThreshold = intention.responseProbabilityThreshold;
        base.intentionCheckerContextLength = intention.contextLength;
        base.intentionCheckerApiKey = intention.apiKey;
        base.intentionCheckerBaseUrl = intention.baseUrl;
        base.intentionCheckerModel = intention.model;
        base.intentionCheckingSystemMessage = intention.prompts.systemMessage;
        base.gateMentionsWithIntention = intention.checkMentions;
        base.mentionGateSystemMessage = intention.prompts.mentionSystemMessage;

        // Bot settings
        base.botColor = bot.color;
        base.timeZone = bot.timeZone;
        base.contextSize = bot.contextSize;
        base.inheritCmdSourcePermission = bot.inheritCmdSourcePermission;
        base.disableDevEasterEgg = bot.disableDevEasterEgg;
        base.onlyRespondToMention = bot.onlyRespondToMention;
        base.mentionKeywords = new ArrayList<>(bot.mentionKeywords);

        // Game events
        base.enableGameEvents = events.enabled;
        base.enableJoinLeaveEvents = events.joinLeaveEvents;
        base.enableDeathEvents = events.deathEvents;

        // Debug
        base.enableDebugFileLogging = debug.enableFileLogging;

        return base;
    }
}
