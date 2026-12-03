#Run "pip install yfinance" in a terminal

import yfinance as yf
tickers = [
    "AAPL",
    "MSFT",
    "GOOGL",
    "AMZN",
    "NVDA",
    "META",
    "TSLA",
    "NFLX",
    "DIS",
    "KO",
]
for symbol in tickers:
    stock = yf.Ticker(symbol)
    current_price = stock.history(period="1d")["Close"].iloc[-1]
    info = stock.info

    print(info["longName"])
    print(info["website"])
    print("Current Price:", current_price)

user_ticker = input("Enter symbol ")
user_stock = yf.Ticker(user_ticker)
current_price = user_stock.history(period="1d")["Close"].iloc[-1]
info = user_stock.info

print(info["longName"])
print(info["website"])
print("Current Price:", current_price)
