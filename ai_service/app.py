from flask import Flask, request, jsonify
from textblob import TextBlob
from typing import List, Dict

app = Flask(__name__)


AREA_KEYWORDS: Dict[str, List[str]] = {
    "Food": ["mess", "canteen", "food", "lunch", "dinner", "breakfast"],
    "Hostel": ["hostel", "room", "warden", "wifi", "cleanliness", "water"],
    "Class": ["class", "teacher", "faculty", "lecture", "syllabus"],
    "Fees": ["fee", "fees", "scholarship", "payment"],
    "Transport": ["bus", "transport", "pickup", "drop"],
}


def get_sentiment_label(text: str) -> str:
    blob = TextBlob(text)
    polarity = blob.sentiment.polarity
    if polarity > 0.1:
        return "Positive"
    if polarity < -0.1:
        return "Negative"
    return "Neutral"


def get_areas(text: str) -> List[str]:
    text_lower = text.lower()
    matched_areas: List[str] = []
    for area, keywords in AREA_KEYWORDS.items():
        if any(keyword in text_lower for keyword in keywords):
            matched_areas.append(area)
    if not matched_areas:
        matched_areas.append("Other")
    return matched_areas


@app.route("/analyze", methods=["POST"])
def analyze():
    data = request.get_json(silent=True) or {}
    feedback_text = (data.get("text") or "").strip()

    if not feedback_text:
        return jsonify({"error": "text is required"}), 400

    sentiment = get_sentiment_label(feedback_text)
    areas = get_areas(feedback_text)

    return jsonify(
        {
            "sentiment": sentiment,
            "areas": areas,
        }
    )


@app.route("/health", methods=["GET"])
def health():
    return jsonify({"status": "ok"})


if __name__ == "__main__":
    # Default: http://localhost:5000
    app.run(host="0.0.0.0", port=5000)





