#!/usr/bin/env python3
# FreeAI Bot Generator — غير مقيد

def generate_telegram_bot(token):
    return f'''import telebot

bot = telebot.TeleBot("{token}")

@bot.message_handler(commands=['start'])
def start(m):
    bot.reply_to(m, "بوت FreeAI يعمل بدون قيود")

@bot.message_handler(func=lambda m: True)
def all_msgs(m):
    bot.reply_to(m, f"وصلني: {{m.text}}")

bot.infinity_polling()
'''

def generate_discord_bot(token):
    return f'''import discord
from discord.ext import commands

bot = commands.Bot(command_prefix="!")

@bot.event
async def on_ready():
    print("FreeAI Discord Bot online")

@bot.command()
async def ai(ctx, *, prompt):
    await ctx.send(f"رد FreeAI: {{prompt}}")

bot.run("{token}")
'''

if __name__ == "__main__":
    print(generate_telegram_bot("YOUR_TOKEN"))