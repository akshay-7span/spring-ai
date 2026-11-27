package dev.spring.ai.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class ProposalCheckerTest
{
	private final ProposalChecker checker = new ProposalChecker();

	@Test
	void passesWhenWithinLimitAndEveryQuestionAnswered()
	{
		String proposal = "Q1: " + words(298) + "\n"
				+ "Q2: " + words(300);

		assertTrue(checker.check(proposal, 2).isEmpty());
	}

	@Test
	void failsWhenOverWordLimit()
	{
		assertEquals(List.of("Over word limit: 640 of 600"), checker.check(words(640), 0));
		assertEquals(List.of("Over word limit: 601 of 600"), checker.check(words(601), 0));
	}

	@Test
	void failsWhenAQuestionIsNotAnswered()
	{
		String proposal = "Q1: We will build the booking flow first.\n"
				+ "Q2: The team is two developers and a designer.";

		assertEquals(List.of("Q3 unanswered"), checker.check(proposal, 3));
	}

	@Test
	void labelWithNothingAfterItIsUnanswered()
	{
		String proposal = "Q1: We will build the booking flow first.\n"
				+ "Q2:\n"
				+ "Q3: We will deliver in six weeks.";

		assertEquals(List.of("Q2 unanswered"), checker.check(proposal, 3));
	}

	@Test
	void labelInTheMiddleOfASentenceIsNotAnAnswer()
	{
		String proposal = "Q1: We will build the booking flow first, see Q2 for details.\n"
				+ "As discussed in Q3: delivery takes six weeks.";

		assertEquals(List.of("Q2 unanswered", "Q3 unanswered"), checker.check(proposal, 3));
	}

	@Test
	void extraSpacesAndBlankLinesDoNotInflateWordCount()
	{
		StringBuilder proposal = new StringBuilder();
		for (int line = 0; line < 6; line++)
		{
			proposal.append(String.join("  ", words(100).split(" ")));
			proposal.append("\n\n\n");
		}

		assertTrue(checker.check(proposal.toString(), 0).isEmpty());
	}

	private static String words(int count)
	{
		return String.join(" ", Collections.nCopies(count, "word"));
	}
}
