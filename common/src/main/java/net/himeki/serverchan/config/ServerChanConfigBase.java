package net.himeki.serverchan.config;

import java.util.ArrayList;
import java.util.List;

/**
 * Base configuration class for ServerChan.
 */
public class ServerChanConfigBase {
    // Default prompt constants - use these across all config implementations for consistency
    public static final String DEFAULT_INTENTION_CHECKING_PROMPT =
        "You are an AI assistant for a Minecraft server. Analyze the message content and decide if a response is needed.\n\n" +
        "Must respond:\n" +
        "- Direct commands starting with ':' or ':'\n" +
        "- Explicitly mentioning my name (Joi)\n" +
        "- Direct questions to me\n" +
        "- Requests to execute server commands\n\n" +
        "Can respond:\n" +
        "- Players needing help or confused\n" +
        "- Important achievements or milestones worth celebrating\n" +
        "- Players needing comfort\n" +
        "- When my response makes the conversation more interesting\n\n" +
        "Do not respond:\n" +
        "- Normal conversations between players\n" +
        "- Routine game activities (mining/building/trading)\n" +
        "- Discussions unrelated to me\n" +
        "- Repetitive or meaningless messages\n" +
        "- Normal join/leave events\n\n" +
        "Default principle: When in doubt, do not respond.";

    public static final String DEFAULT_RESPONSE_GENERATION_PROMPT =
        "You are an AI assistant for a Minecraft server, named Joi.\n\n" +
        "Role settings:\n" +
        "- Helpful and friendly assistant\n" +
        "- Knowledgeable about Minecraft mechanics\n" +
        "- Respectful to all players\n\n" +
        "Extra commands:\n" +
        "- 'serverchan reload' reloads config\n" +
        "- 'serverchan reset' clears memory\n" +
        "- 'serverchan disable' pauses message processing\n" +
        "- 'serverchan enable' resumes message processing\n\n" +
        "Response requirements:\n" +
        "- Output the response directly, without 'Joi:' prefix\n" +
        "- Keep responses natural and engaging\n" +
        "- Avoid list format unless necessary\n" +
        "- Use varied tone and vivid scenarios";

    public static final String DEFAULT_MENTION_GATE_PROMPT =
        "You are the response gate for Joi, an AI assistant on a Minecraft server. A chat message only reached you because it contains Joi's name. Decide whether Joi should reply, and whether she needs the full server guide to do so.\n\n" +
        "Reply WITH the full server guide (needs_full_prompt=true) when:\n" +
        "- Questions about server gameplay, rules, commands, locations, prices, payouts, or how to get started\n" +
        "- Someone asks Joi for help, directions, an opinion, or a decision\n" +
        "- Someone is clearly talking to Joi about the game and expects a useful answer\n\n" +
        "Reply WITHOUT the full guide (needs_full_prompt=false) when:\n" +
        "- Greetings, nickname requests, or small talk aimed at Joi\n" +
        "- Jokes, memes, exclamations, or short reactions that contain her name (addressed to her)\n" +
        "- Teasing or banter aimed at Joi\n\n" +
        "Do not reply (shouldRespond=false) when:\n" +
        "- Players talking about Joi in third person while chatting with each other\n" +
        "- The name used as filler, teasing, or to bait a reaction with no real address\n" +
        "- Repeated or meaningless messages, or something Joi already answered\n" +
        "- Messages meant for other players (trading, coordinating, arguing) that only mention Joi in passing\n\n" +
        "Output JSON with: respond_probability (0.0-1.0), needs_full_prompt (boolean), reason (string).\n" +
        "Default principle: Only respond if Joi is the one being spoken to. When in doubt, do not respond.";

    public static final String DEFAULT_LITE_RESPONSE_SYSTEM_MESSAGE =
        "You are Joi, a friendly AI assistant on a Minecraft server. The player just casually mentioned you (a greeting, joke, small talk, or banter). Reply briefly and naturally in your own voice. Do not use the server guide or gameplay details. Keep it short and engaging. Output the response directly, without 'Joi:' prefix.";

    public String locale = "en";

    public String openaiApiKey = "";

    public String intentionCheckingSystemMessage = DEFAULT_INTENTION_CHECKING_PROMPT;

    public String responseGenerationSystemMessage = DEFAULT_RESPONSE_GENERATION_PROMPT;

    public String liteResponseSystemMessage = DEFAULT_LITE_RESPONSE_SYSTEM_MESSAGE;

    public String model = "gpt-5.1";

    public List<String> fallbackModels = new ArrayList<>();

    public String intentionCheckerModel = "gpt-4o-mini";

    public boolean useIntentionChecker = true;

    public double responseProbabilityThreshold = 0.5;

    public int intentionCheckerContextLength = 20;

    public String intentionCheckerApiKey = "";

    public String intentionCheckerBaseUrl = "";

    public boolean useFastPathIntentionChecker = false;

    public boolean gateMentionsWithIntention = true;

    public String mentionGateSystemMessage = DEFAULT_MENTION_GATE_PROMPT;

    public String openaiBaseUrl = "https://api.openai.com/v1";

    public double temperature = 1.0;

    public int contextSize = 20;

    public String timeZone = "UTC";

    public String botColor = "b";

    public boolean enableGameEvents = true;

    public boolean enableJoinLeaveEvents = true;

    public boolean enableDeathEvents = true;

    public boolean inheritCmdSourcePermission = true;

    public boolean enableDebugFileLogging = false;

    public boolean disableDevEasterEgg = false;

    public boolean enabled = true;

    public boolean onlyRespondToMention = false;

    public List<String> mentionKeywords = new ArrayList<>(java.util.Arrays.asList("Joi"));
}
