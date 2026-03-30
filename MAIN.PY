# =========================
# IMPORT LIBRARIES
# =========================
import nltk
import spacy
import string
from nltk.corpus import stopwords
from nltk.stem import PorterStemmer, WordNetLemmatizer
from sklearn.metrics import accuracy_score, precision_score, recall_score, f1_score

# =========================
# DOWNLOAD NLTK DATA (RUN 1 TIME)
# =========================
nltk.download('punkt')
nltk.download('stopwords')
nltk.download('wordnet')

# =========================
# INPUT TEXT
# =========================
sentences = [
    "I love learning natural language processing.",
    "Python is a powerful programming language.",
    "Text preprocessing improves machine learning models."
]

# =========================
# SETUP
# =========================
stop_words = set(stopwords.words('english'))
stemmer = PorterStemmer()
lemmatizer = WordNetLemmatizer()
nlp = spacy.load("en_core_web_sm")

# =========================
# NLTK PREPROCESSING
# =========================
def preprocess_nltk(text):
    print("\n--- NLTK PROCESS ---")

    # Tokenization
    tokens = nltk.word_tokenize(text)
    print("Tokens:", tokens)

    # Lowercasing
    tokens = [w.lower() for w in tokens]
    print("Lower:", tokens)

    # Remove punctuation
    tokens = [w for w in tokens if w not in string.punctuation]
    print("No punctuation:", tokens)

    # Remove stopwords
    tokens = [w for w in tokens if w not in stop_words]
    print("No stopwords:", tokens)

    # Stemming
    stemmed = [stemmer.stem(w) for w in tokens]
    print("Stemmed:", stemmed)

    # Lemmatization
    lemmatized = [lemmatizer.lemmatize(w) for w in tokens]
    print("Lemmatized:", lemmatized)

    return lemmatized

# =========================
# SPACY PREPROCESSING
# =========================
def preprocess_spacy(text):
    print("\n--- SPACY PROCESS ---")

    doc = nlp(text)

    tokens = []
    lemmas = []

    for token in doc:
        if not token.is_stop and not token.is_punct:
            tokens.append(token.text.lower())
            lemmas.append(token.lemma_.lower())

    print("Tokens:", tokens)
    print("Lemmatized:", lemmas)

    return lemmas

# =========================
# RUN PROCESSING
# =========================
nltk_output = []
spacy_output = []

for s in sentences:
    print("\n==============================")
    print("Sentence:", s)

    nltk_result = preprocess_nltk(s)
    spacy_result = preprocess_spacy(s)

    nltk_output.append(nltk_result)
    spacy_output.append(spacy_result)

# =========================
# GOLD DATA (EXPECTED RESULT)
# =========================
gold = [
    ['love', 'learn', 'natural', 'language', 'processing'],
    ['python', 'powerful', 'programming', 'language'],
    ['text', 'preprocessing', 'improve', 'machine', 'learning', 'model']
]

# =========================
# EVALUATION
# =========================
def flatten(lst):
    return [item for sublist in lst for item in sublist]

gold_flat = flatten(gold)
nltk_flat = flatten(nltk_output)
spacy_flat = flatten(spacy_output)

# Make same length
min_len = min(len(gold_flat), len(nltk_flat), len(spacy_flat))
gold_flat = gold_flat[:min_len]
nltk_flat = nltk_flat[:min_len]
spacy_flat = spacy_flat[:min_len]

# Convert to binary comparison
def compare(pred, gold):
    return [1 if p == g else 0 for p, g in zip(pred, gold)]

gold_binary = [1]*len(gold_flat)
nltk_binary = compare(nltk_flat, gold_flat)
spacy_binary = compare(spacy_flat, gold_flat)

# Evaluation function
def evaluate(name, pred):
    print(f"\n===== {name} EVALUATION =====")
    print("Accuracy :", accuracy_score(gold_binary, pred))
    print("Precision:", precision_score(gold_binary, pred))
    print("Recall   :", recall_score(gold_binary, pred))
    print("F1-score :", f1_score(gold_binary, pred))

evaluate("NLTK", nltk_binary)
evaluate("spaCy", spacy_binary)