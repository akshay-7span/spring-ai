package dev.spring.ai.proposal;

import java.util.ArrayList;
import java.util.List;

/**
 * Checks a written proposal against a brief: it must stay within the word limit
 * and answer every question in the brief (Q1, Q2, ...).
 */
public class ProposalChecker
{
	static final int WORD_LIMIT = 600;

	/**
	 * Checks a proposal and returns every problem found.
	 *
	 * @param proposal      the proposal text
	 * @param questionCount the number of questions in the brief, labelled Q1 to Qn
	 * @return the problems found; an empty list means the proposal passes
	 */
	public List<String> check(String proposal, int questionCount)
	{
		List<String> problems = new ArrayList<>();

		int wordCount = countWords(proposal);
		int excess = wordCount - WORD_LIMIT;
		if (excess > 1)
		{
			problems.add("Over word limit: " + wordCount + " of " + WORD_LIMIT);
		}

		String[] lines = proposal.split("\\R");
		for (int i = 1; i <= questionCount; i++)
		{
			String label = "Q" + i;
			if (!isAnswered(lines, label))
			{
				problems.add(label + " unanswered");
			}
		}

		return problems;
	}

	/**
	 * Counts the words in a piece of text.
	 *
	 * @param text the text to count
	 * @return the number of words
	 */
	public int countWords(String text)
	{
		String trimmed = text.trim();
		if (trimmed.isEmpty())
		{
			return 0;
		}
		return trimmed.split(" ").length;
	}

	private boolean isAnswered(String[] lines, String label)
	{
		String prefix = label + ":";
		for (String line : lines)
		{
			String trimmed = line.trim();
			if (trimmed.startsWith(prefix) && trimmed.length() > label.length())
			{
				return true;
			}
		}
		return false;
	}
}
